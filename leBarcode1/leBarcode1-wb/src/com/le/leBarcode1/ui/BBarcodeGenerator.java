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

@NiagaraType
@NiagaraProperty(
        name = "value",
        type = "double",
        defaultValue = "0"
)
@NiagaraProperty(
        name = "text",
        type = "String",
        defaultValue = ""
)

public class BBarcodeGenerator
    extends BWidget
{
//region /*+ ------------ BEGIN BAJA AUTO GENERATED CODE ------------ +*/
//@formatter:off
/*@ $com.le.leBarcode1.ui.BBarcodeGenerator(3796587420)1.0$ @*/
/* Generated Sat Dec 12 15:57:45 ICT 2026 by Slot-o-Matic (c) Tridium, Inc. 2012-2026 */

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

  //region Property "text"

  /**
   * Slot for the {@code text} property.
   * @see #getText
   * @see #setText
   */
  public static final Property text = newProperty(0, "", null);

  /**
   * Get the {@code text} property.
   * @see #text
   */
  public String getText() { return getString(text); }

  /**
   * Set the {@code text} property.
   * @see #text
   */
  public void setText(String v) { setString(text, v, null); }

  //endregion Property "text"

  //region Type

  @Override
  public Type getType() { return TYPE; }
  public static final Type TYPE = Sys.loadType(BBarcodeGenerator.class);

  //endregion Type

//@formatter:on
//endregion /*+ ------------ END BAJA AUTO GENERATED CODE -------------- +*/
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
