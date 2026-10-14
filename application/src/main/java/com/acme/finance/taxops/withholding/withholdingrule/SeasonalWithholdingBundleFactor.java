package com.acme.finance.taxops.withholding.withholdingrule;

/** One step of the seasonal withholding bundle calculation. */
public interface SeasonalWithholdingBundleFactor {
    String describe();

    double adjust(SeasonalWithholdingBundle item, double value);
}
