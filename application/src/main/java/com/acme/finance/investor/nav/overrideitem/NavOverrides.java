package com.acme.finance.investor.nav.overrideitem;

public final class NavOverrides {
    private NavOverrides() {}

    /** Starts a nav override in status planned. */
    public static NavOverride newNavOverride(String code, String label) {
        return new NavOverride(code, label, 0.0, 0, "", 0.0, "", "", "", "", 0, NavOverrideStatus.PLANNED);
    }
}
