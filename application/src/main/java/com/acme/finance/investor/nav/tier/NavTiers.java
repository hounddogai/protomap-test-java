package com.acme.finance.investor.nav.tier;

public final class NavTiers {
    private NavTiers() {}

    /** Starts a nav tier in status new. */
    public static NavTier newNavTier(String code, String label) {
        return new NavTier(code, label, 0.0, "", "", "", 0, 0, false, 0, NavTierStatus.NEW);
    }
}
