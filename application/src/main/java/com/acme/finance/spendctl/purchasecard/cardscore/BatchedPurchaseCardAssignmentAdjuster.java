package com.acme.finance.spendctl.purchasecard.cardscore;

/** One step of the batched purchase card assignment calculation. */
public interface BatchedPurchaseCardAssignmentAdjuster {
    String describe();

    double adjust(BatchedPurchaseCardAssignment item, double value);
}
