package com.acme.finance.spendctl.receipt.notice;

/** One step of the default receipt template calculation. */
public interface DefaultReceiptTemplateStep {
    String describe();

    double adjust(DefaultReceiptTemplate item, double value);
}
