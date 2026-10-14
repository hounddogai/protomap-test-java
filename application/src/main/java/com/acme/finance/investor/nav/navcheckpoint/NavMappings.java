package com.acme.finance.investor.nav.navcheckpoint;

public final class NavMappings {
    private NavMappings() {}

    /** Starts a nav mapping in status draft. */
    public static NavMapping newNavMapping(String code, String title) {
        return new NavMapping(code, title, 0, 0, "", 0, 0.0, 0, "", 0.0, NavMappingStatus.DRAFT);
    }
}
