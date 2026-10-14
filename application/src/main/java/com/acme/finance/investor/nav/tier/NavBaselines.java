package com.acme.finance.investor.nav.tier;

public final class NavBaselines {
    private NavBaselines() {}

    /** Starts a nav baseline in status requested. */
    public static NavBaseline newNavBaseline(String code, String label) {
        return new NavBaseline(code, label, "", 0.0, "", "", "", "", 0, NavBaselineStatus.REQUESTED);
    }
}
