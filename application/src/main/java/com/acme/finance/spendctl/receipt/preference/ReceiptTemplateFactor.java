package com.acme.finance.spendctl.receipt.preference;

/** One step of the receipt template calculation. */
public interface ReceiptTemplateFactor {
    String describe();

    double adjust(ReceiptTemplate item, double value);
}
