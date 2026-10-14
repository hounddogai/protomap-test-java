package com.acme.finance.spendctl.policybreach.manualbreachwindow;

public final class LegacyPolicyBreachWindows {
    private LegacyPolicyBreachWindows() {}

    /** Starts a legacy policy breach window in status new. */
    public static LegacyPolicyBreachWindow newLegacyPolicyBreachWindow(String code, String name) {
        return new LegacyPolicyBreachWindow(code, name, false, 0.0, "", 0, "", LegacyPolicyBreachWindowStatus.NEW);
    }
}
