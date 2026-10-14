package com.acme.finance.investor.nav.batch;

public final class CappedNavProfiles {
    private CappedNavProfiles() {}

    /** Starts a capped nav profile in status new. */
    public static CappedNavProfile newCappedNavProfile(String code, String name) {
        return new CappedNavProfile(code, name, 0.0, 0.0, "", CappedNavProfileStatus.NEW);
    }
}
