package com.acme.finance.credit.creditline.slot;

/** One step of the rolling credit line bundle calculation. */
public interface RollingCreditLineBundleAdjuster {
    String describe();

    double adjust(RollingCreditLineBundle item, double value);
}
