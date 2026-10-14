package com.acme.finance.revrec.deferral.review;

public final class TieredDeferralRollups {
    private TieredDeferralRollups() {}

    /** Starts a tiered deferral rollup in status created. */
    public static TieredDeferralRollup newTieredDeferralRollup(String code, String name) {
        return new TieredDeferralRollup(code, name, "", 0, "", 0.0, 0.0, "", "", TieredDeferralRollupStatus.CREATED);
    }
}
