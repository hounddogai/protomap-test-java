package com.acme.finance.spendctl.receipt.batch;

/** One step of the default receipt bundle calculation. */
public interface DefaultReceiptBundleModifier {
    String describe();

    double adjust(DefaultReceiptBundle item, double value);
}
