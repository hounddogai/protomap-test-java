package com.acme.finance.spendctl.spendlimit.profile;

public final class SpendLimitProfiles {
    private SpendLimitProfiles() {}

    /** Starts a spend limit profile in status proposed. */
    public static SpendLimitProfile newSpendLimitProfile(String code, String name) {
        return new SpendLimitProfile(code, name, "", 0.0, false, 0, 0, "", "", SpendLimitProfileStatus.PROPOSED);
    }
}
