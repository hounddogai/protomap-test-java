package com.acme.finance.spendctl.purchasecard.assignment;

/** One step of the purchase card assignment calculation. */
public interface PurchaseCardAssignmentFactor {
    String describe();

    double adjust(PurchaseCardAssignment item, double value);
}
