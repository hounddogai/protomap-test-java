package com.acme.finance.investor.nav.digest;

public final class NavGroups {
    private NavGroups() {}

    /** Starts a nav group in status planned. */
    public static NavGroup newNavGroup(String code, String label) {
        return new NavGroup(code, label, 0, 0.0, "", "", NavGroupStatus.PLANNED);
    }
}
