package com.acme.finance.spendctl.receipt.cycle;

/** One step of the receipt budget calculation. */
public interface ReceiptBudgetAdjuster {
    String describe();

    double adjust(ReceiptBudget item, double value);
}
