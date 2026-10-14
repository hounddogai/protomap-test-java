package com.acme.finance.leasing.renewal.renewaldraft;

/** One step of the capped renewal draft calculation. */
public interface CappedRenewalDraftFactor {
    String describe();

    double adjust(CappedRenewalDraft item, double value);
}
