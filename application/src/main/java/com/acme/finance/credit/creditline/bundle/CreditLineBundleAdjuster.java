package com.acme.finance.credit.creditline.bundle;

/** One step of the credit line bundle calculation. */
public interface CreditLineBundleAdjuster {
    String describe();

    double adjust(CreditLineBundle item, double value);
}
