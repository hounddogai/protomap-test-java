package com.acme.finance.spendctl.receipt.receiptagreement;

/** One step of the receipt mapping calculation. */
public interface ReceiptMappingAdjuster {
    String describe();

    double adjust(ReceiptMapping item, double value);
}
