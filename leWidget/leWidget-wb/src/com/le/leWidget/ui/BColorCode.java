package com.le.leWidget.ui;

import javax.baja.gx.BBrush;
import javax.baja.gx.BColor;
import javax.baja.gx.BRectGeom;
import javax.baja.gx.Graphics;
import javax.baja.nre.annotations.Facet;
import javax.baja.nre.annotations.NiagaraProperty;
import javax.baja.nre.annotations.NiagaraType;
import javax.baja.sys.*;
import javax.baja.ui.BWidget;
import javax.baja.util.Lexicon;
import java.text.MessageFormat;
import java.util.logging.Logger;

@NiagaraType
@NiagaraProperty(
        name = "red",
        type = "int",
        defaultValue = "0",
        facets = {
                @Facet(name = "BFacets.MIN", value = "0"),
                @Facet(name = "BFacets.MAX", value = "255"),
        }
)
@NiagaraProperty(
        name = "green",
        type = "int",
        defaultValue = "0",
        facets = {
                @Facet(name = "BFacets.MIN", value = "0"),
                @Facet(name = "BFacets.MAX", value = "255"),
        }
)
@NiagaraProperty(
        name = "blue",
        type = "int",
        defaultValue = "0",
        facets = {
                @Facet(name = "BFacets.MIN", value = "0"),
                @Facet(name = "BFacets.MAX", value = "255"),
        }
)

public class BColorCode
    extends BWidget
{
//region /*+ ------------ BEGIN BAJA AUTO GENERATED CODE ------------ +*/
//@formatter:off
/*@ $com.le.leWidget.ui.BColorCode(4123635840)1.0$ @*/
/* Generated Sat Dec 12 22:11:21 ICT 2026 by Slot-o-Matic (c) Tridium, Inc. 2012-2026 */

  //region Property "red"

  /**
   * Slot for the {@code red} property.
   * @see #getRed
   * @see #setRed
   */
  public static final Property red = newProperty(0, 0, BFacets.make(BFacets.make(BFacets.MIN, 0), BFacets.make(BFacets.MAX, 255)));

  /**
   * Get the {@code red} property.
   * @see #red
   */
  public int getRed() { return getInt(red); }

  /**
   * Set the {@code red} property.
   * @see #red
   */
  public void setRed(int v) { setInt(red, v, null); }

  //endregion Property "red"

  //region Property "green"

  /**
   * Slot for the {@code green} property.
   * @see #getGreen
   * @see #setGreen
   */
  public static final Property green = newProperty(0, 0, BFacets.make(BFacets.make(BFacets.MIN, 0), BFacets.make(BFacets.MAX, 255)));

  /**
   * Get the {@code green} property.
   * @see #green
   */
  public int getGreen() { return getInt(green); }

  /**
   * Set the {@code green} property.
   * @see #green
   */
  public void setGreen(int v) { setInt(green, v, null); }

  //endregion Property "green"

  //region Property "blue"

  /**
   * Slot for the {@code blue} property.
   * @see #getBlue
   * @see #setBlue
   */
  public static final Property blue = newProperty(0, 0, BFacets.make(BFacets.make(BFacets.MIN, 0), BFacets.make(BFacets.MAX, 255)));

  /**
   * Get the {@code blue} property.
   * @see #blue
   */
  public int getBlue() { return getInt(blue); }

  /**
   * Set the {@code blue} property.
   * @see #blue
   */
  public void setBlue(int v) { setInt(blue, v, null); }

  //endregion Property "blue"

  //region Type

  @Override
  public Type getType() { return TYPE; }
  public static final Type TYPE = Sys.loadType(BColorCode.class);

  //endregion Type

//@formatter:on
//endregion /*+ ------------ END BAJA AUTO GENERATED CODE -------------- +*/

        @Override
        public BIcon getIcon() { return icon; }

        @Override
        public void paint(Graphics g)
        {
                try {
                        g.setBrush(BBrush.makeSolid(BColor.make(getRed(), getGreen(), getBlue(), 255)));
                        g.fillRect(0,0,100,100);
//                        g.fill(BRectGeom.make(0,0,100,100));
                } catch (Exception e) {
                        log.severe(MessageFormat.format(
                                lex.getText("barcodeGenerator.paint.error"),
                                new Object[] { e }
                        ));
                }
        }

        private static final Lexicon lex = Lexicon.make("leBarcode1");
        private static final Logger log = Logger.getLogger("leBarcode1");
        private static final BIcon icon = BIcon.std("shapes/squareGray.png");
}