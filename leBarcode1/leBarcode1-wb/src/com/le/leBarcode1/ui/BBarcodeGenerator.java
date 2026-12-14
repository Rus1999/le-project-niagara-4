package com.le.leBarcode1.ui;

import org.krysalis.barcode4j.BarcodeDimension;
import org.krysalis.barcode4j.impl.code39.Code39Bean;
import org.krysalis.barcode4j.output.bitmap.BitmapCanvasProvider;
import org.krysalis.barcode4j.tools.UnitConv;

import javax.baja.gx.BImage;
import javax.baja.gx.Graphics;
import javax.baja.nre.annotations.NiagaraProperty;
import javax.baja.nre.annotations.NiagaraType;
import javax.baja.sys.BIcon;
import javax.baja.ui.BWidget;
import javax.baja.sys.Property;
import javax.baja.sys.Sys;
import javax.baja.sys.Type;
import javax.baja.util.Lexicon;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.text.DecimalFormat;
import java.text.MessageFormat;
import java.util.logging.Logger;

/**
 * A Niagara UI widget that renders a Code 39 barcode based on the numeric
 * {@link #value} property.
 *
 * <p>The {@code value} is formatted using the {@code 000.000} decimal pattern
 * and encoded into a 150 DPI binary JPEG image via Barcode4J during
 * {@link #paint(Graphics)}.</p>
 *
 * <p>Use directly inside PX graphic file</p>
 *
 * @author PunyaRus
 */

@NiagaraType
@NiagaraProperty(
        name = "value",
        type = "double",
        defaultValue = "0"
)
public class BBarcodeGenerator
    extends BWidget
{
//region /*+ ------------ BEGIN BAJA AUTO GENERATED CODE ------------ +*/
//@formatter:off
/*@ $com.le.leBarcode1.ui.BBarcodeGenerator(834168894)1.0$ @*/
/* Generated Mon Dec 14 15:46:16 ICT 2026 by Slot-o-Matic (c) Tridium, Inc. 2012-2026 */

  //region Property "value"

  /**
   * Slot for the {@code value} property.
   * @see #getValue
   * @see #setValue
   */
  public static final Property value = newProperty(0, 0, null);

  /**
   * Get the {@code value} property.
   * @see #value
   */
  public double getValue() { return getDouble(value); }

  /**
   * Set the {@code value} property.
   * @see #value
   */
  public void setValue(double v) { setDouble(value, v, null); }

  //endregion Property "value"

  //region Type

  @Override
  public Type getType() { return TYPE; }
  public static final Type TYPE = Sys.loadType(BBarcodeGenerator.class);

  //endregion Type

//@formatter:on
//endregion /*+ ------------ END BAJA AUTO GENERATED CODE -------------- +*/

    /**
     * Renders the Code 39 barcode onto the widget canvas.
     *
     * <p>Formats the current {@link #getValue() value} property as {@code 000.000},
     * generates an in-memory 150 DPI barcode bitmap, and draws it onto the
     * provided graphics context. Logs a severe error if barcode generation fails.</p>
     *
     * @param g the Baja {@link Graphics} context used to paint the widget
     */
    @Override
    public void paint (Graphics g) {
        try {
            Code39Bean bean = new Code39Bean();

            // config barcode generator
            final int dpi = 150;
            bean.setModuleWidth(UnitConv.in2mm(1.0f / dpi)); // narrow bar to 1 px
            bean.setWideFactor(3);
            bean.doQuietZone(false);

            String barcodeText = df3.format(this.getValue());

            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8*1024);
            BitmapCanvasProvider bitmapCanvasProvider = new BitmapCanvasProvider(
                    byteArrayOutputStream,
                    "image/jpeg",
                    dpi,
                    BufferedImage.TYPE_BYTE_BINARY,
                    false,
                    0
            );

            bean.generateBarcode(bitmapCanvasProvider, barcodeText);

            bitmapCanvasProvider.finish();

            BarcodeDimension barcodeDimension = bean.calcDimensions(barcodeText);
            double barcodeWidth = barcodeDimension.getWidth();
            double barcodeHeight = barcodeDimension.getHeight();

            g.drawImage(
                    BImage.make(byteArrayOutputStream.toByteArray()),
                    barcodeWidth,
                    barcodeHeight
            );

        } catch (Exception e) {
            log.severe(MessageFormat.format(
                    lex.getText("barcodeGenerator.paint.error"),
                    new Object[] { e }
            ));
        }
    }

    private static final Lexicon lex = Lexicon.make("leBarcode1");
    private static final Logger log  = Logger.getLogger("leBarcode1");
    private static final DecimalFormat df3 = new DecimalFormat("000.000");
    private static final BIcon icon = BIcon.std("distributeHorizontal.png");
}
