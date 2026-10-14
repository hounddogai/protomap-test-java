package com.acme.finance.revrec.deferral.assignment;

public final class DeferralRollups {
    private DeferralRollups() {}

    /** Starts a deferral rollup in status draft. */
    public static DeferralRollup newDeferralRollup(String code, String label) {
        return new DeferralRollup(code, label, "", 0.0, "", DeferralRollupStatus.DRAFT);
    }
}
