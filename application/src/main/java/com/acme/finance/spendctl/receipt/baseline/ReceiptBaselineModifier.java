package com.acme.finance.spendctl.receipt.baseline;

/** One step of the receipt baseline calculation. */
public interface ReceiptBaselineModifier {
    String describe();

    double adjust(ReceiptBaseline item, double value);
}
