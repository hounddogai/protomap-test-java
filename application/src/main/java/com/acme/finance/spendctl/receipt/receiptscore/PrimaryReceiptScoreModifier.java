package com.acme.finance.spendctl.receipt.receiptscore;

/** One step of the primary receipt score calculation. */
public interface PrimaryReceiptScoreModifier {
    String describe();

    double adjust(PrimaryReceiptScore item, double value);
}
