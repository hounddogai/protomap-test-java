package com.acme.finance.taxops.withholding.bundle;

/** One step of the withholding bundle calculation. */
public interface WithholdingBundleFactor {
    String describe();

    double adjust(WithholdingBundle item, double value);
}
