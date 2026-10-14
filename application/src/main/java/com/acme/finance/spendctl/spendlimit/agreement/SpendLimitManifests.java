package com.acme.finance.spendctl.spendlimit.agreement;

public final class SpendLimitManifests {
    private SpendLimitManifests() {}

    /** Starts a spend limit manifest in status idle. */
    public static SpendLimitManifest newSpendLimitManifest(String code, String label) {
        return new SpendLimitManifest(code, label, 0, 0.0, "", 0.0, SpendLimitManifestStatus.IDLE);
    }
}
