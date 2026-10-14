package com.acme.finance.taxops.withholding.schedule;

/** One step of the weighted withholding bundle calculation. */
public interface WeightedWithholdingBundleAdjuster {
    String describe();

    double adjust(WeightedWithholdingBundle item, double value);
}
