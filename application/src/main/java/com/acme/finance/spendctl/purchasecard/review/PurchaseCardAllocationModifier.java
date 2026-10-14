package com.acme.finance.spendctl.purchasecard.review;

/** One step of the purchase card allocation calculation. */
public interface PurchaseCardAllocationModifier {
    String describe();

    double adjust(PurchaseCardAllocation item, double value);
}
