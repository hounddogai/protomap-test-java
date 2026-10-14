package com.acme.finance.investor.nav.preference;

public final class CappedNavGroups {
    private CappedNavGroups() {}

    /** Starts a capped nav group in status proposed. */
    public static CappedNavGroup newCappedNavGroup(String code, String name) {
        return new CappedNavGroup(code, name, 0, "", 0.0, 0, false, CappedNavGroupStatus.PROPOSED);
    }
}
