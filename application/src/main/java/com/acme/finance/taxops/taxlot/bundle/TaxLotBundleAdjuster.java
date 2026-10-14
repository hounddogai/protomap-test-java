package com.acme.finance.taxops.taxlot.bundle;

/** One step of the tax lot bundle calculation. */
public interface TaxLotBundleAdjuster {
    String describe();

    double adjust(TaxLotBundle item, double value);
}
