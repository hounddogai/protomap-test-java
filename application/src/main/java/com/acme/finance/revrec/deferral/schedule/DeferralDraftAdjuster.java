package com.acme.finance.revrec.deferral.schedule;

/** One step of the deferral draft calculation. */
public interface DeferralDraftAdjuster {
    String describe();

    double adjust(DeferralDraft item, double value);
}
