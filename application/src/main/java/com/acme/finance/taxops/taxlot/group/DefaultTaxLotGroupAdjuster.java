package com.acme.finance.taxops.taxlot.group;

/** One step of the default tax lot group calculation. */
public interface DefaultTaxLotGroupAdjuster {
    String describe();

    double adjust(DefaultTaxLotGroup item, double value);
}
