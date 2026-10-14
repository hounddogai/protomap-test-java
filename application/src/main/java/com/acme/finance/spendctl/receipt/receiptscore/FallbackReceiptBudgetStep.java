package com.acme.finance.spendctl.receipt.receiptscore;

/** One step of the fallback receipt budget calculation. */
public interface FallbackReceiptBudgetStep {
    String describe();

    double adjust(FallbackReceiptBudget item, double value);
}
