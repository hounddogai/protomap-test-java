package com.acme.finance.spendctl.receipt.receiptscore;

/** One step of the receipt assignment calculation. */
public interface ReceiptAssignmentStep {
    String describe();

    double adjust(ReceiptAssignment item, double value);
}
