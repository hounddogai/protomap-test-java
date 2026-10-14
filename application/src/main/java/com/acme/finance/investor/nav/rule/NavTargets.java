package com.acme.finance.investor.nav.rule;

public final class NavTargets {
    private NavTargets() {}

    /** Starts a nav target in status new. */
    public static NavTarget newNavTarget(String code, String name) {
        return new NavTarget(code, name, "", "", 0.0, 0.0, "", "", 0.0, "", 0, NavTargetStatus.NEW);
    }
}
