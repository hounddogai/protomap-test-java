package com.acme.finance.closeops.accrual.window;

public final class RollingAccrualWindows {
    private RollingAccrualWindows() {}

    /** Starts a rolling accrual window in status new. */
    public static RollingAccrualWindow newRollingAccrualWindow(String code, String name) {
        return new RollingAccrualWindow(code, name, 0, "", "", false, "", 0, "", RollingAccrualWindowStatus.NEW);
    }
}
