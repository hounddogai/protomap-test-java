package com.acme.finance.taxops.taxlot.tier;

/** One step of the tax lot group calculation. */
public interface TaxLotGroupFactor {
    String describe();

    double adjust(TaxLotGroup item, double value);
}
