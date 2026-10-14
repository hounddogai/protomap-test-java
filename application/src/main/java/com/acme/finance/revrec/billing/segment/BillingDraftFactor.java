package com.acme.finance.revrec.billing.segment;

/** One step of the billing draft calculation. */
public interface BillingDraftFactor {
    String describe();

    double adjust(BillingDraft item, double value);
}
