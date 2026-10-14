package com.acme.finance.revrec.billing.billingsegment;

/** One step of the strict billing slot calculation. */
public interface StrictBillingSlotModifier {
    String describe();

    double adjust(StrictBillingSlot item, double value);
}
