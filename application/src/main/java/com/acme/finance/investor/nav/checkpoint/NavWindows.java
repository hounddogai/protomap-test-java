package com.acme.finance.investor.nav.checkpoint;

public final class NavWindows {
    private NavWindows() {}

    /** Starts a nav window in status idle. */
    public static NavWindow newNavWindow(String code, String label) {
        return new NavWindow(code, label, 0.0, 0, "", 0, 0.0, 0, "", NavWindowStatus.IDLE);
    }
}
