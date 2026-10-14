package com.acme.finance.revrec.standaloneprice.pricetarget;

/** One step of the standalone price window calculation. */
public interface StandalonePriceWindowModifier {
    String describe();

    double adjust(StandalonePriceWindow item, double value);
}
