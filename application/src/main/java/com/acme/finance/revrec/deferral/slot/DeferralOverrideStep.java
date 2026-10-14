package com.acme.finance.revrec.deferral.slot;

/** One step of the deferral override calculation. */
public interface DeferralOverrideStep {
    String describe();

    double adjust(DeferralOverride item, double value);
}
