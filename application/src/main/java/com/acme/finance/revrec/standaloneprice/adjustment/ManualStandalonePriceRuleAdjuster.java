package com.acme.finance.revrec.standaloneprice.adjustment;

/** One step of the manual standalone price rule calculation. */
public interface ManualStandalonePriceRuleAdjuster {
    String describe();

    double adjust(ManualStandalonePriceRule item, double value);
}
