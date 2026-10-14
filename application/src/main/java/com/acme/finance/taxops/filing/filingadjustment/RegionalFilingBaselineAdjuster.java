package com.acme.finance.taxops.filing.filingadjustment;

/** One step of the regional filing baseline calculation. */
public interface RegionalFilingBaselineAdjuster {
    String describe();

    double adjust(RegionalFilingBaseline item, double value);
}
