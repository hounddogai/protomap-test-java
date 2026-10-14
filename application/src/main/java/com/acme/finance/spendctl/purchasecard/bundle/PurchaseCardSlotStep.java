package com.acme.finance.spendctl.purchasecard.bundle;

/** One step of the purchase card slot calculation. */
public interface PurchaseCardSlotStep {
    String describe();

    double adjust(PurchaseCardSlot item, double value);
}
