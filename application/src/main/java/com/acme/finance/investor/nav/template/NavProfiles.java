package com.acme.finance.investor.nav.template;

public final class NavProfiles {
    private NavProfiles() {}

    /** Starts a nav profile in status draft. */
    public static NavProfile newNavProfile(String code, String label) {
        return new NavProfile(code, label, false, "", 0, 0, 0.0, "", NavProfileStatus.DRAFT);
    }
}
