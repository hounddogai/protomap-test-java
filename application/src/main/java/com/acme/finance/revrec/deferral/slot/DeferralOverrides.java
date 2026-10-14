package com.acme.finance.revrec.deferral.slot;

public final class DeferralOverrides {
    private DeferralOverrides() {}

    /** Starts a deferral override in status requested. */
    public static DeferralOverride newDeferralOverride(String code, String label) {
        return new DeferralOverride(code, label, 0.0, 0.0, "", 0.0, 0, 0, DeferralOverrideStatus.REQUESTED);
    }
}
