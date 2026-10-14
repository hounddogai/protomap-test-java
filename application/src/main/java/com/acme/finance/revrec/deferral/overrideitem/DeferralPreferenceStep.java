package com.acme.finance.revrec.deferral.overrideitem;

/** One step of the deferral preference calculation. */
public interface DeferralPreferenceStep {
    String describe();

    double adjust(DeferralPreference item, double value);
}
