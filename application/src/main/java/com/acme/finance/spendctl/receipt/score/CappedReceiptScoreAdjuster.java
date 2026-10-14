package com.acme.finance.spendctl.receipt.score;

/** One step of the capped receipt score calculation. */
public interface CappedReceiptScoreAdjuster {
    String describe();

    double adjust(CappedReceiptScore item, double value);
}
