package com.acme.finance.spendctl.purchasecard.policy;

/** One step of the manual purchase card slot calculation. */
public interface ManualPurchaseCardSlotFactor {
    String describe();

    double adjust(ManualPurchaseCardSlot item, double value);
}
