package com.acme.finance.spendctl.receipt.receiptallocation;

/** One step of the receipt exception calculation. */
public interface ReceiptExceptionModifier {
    String describe();

    double adjust(ReceiptException item, double value);
}
