package com.acme.finance.regreport.filing.profile;

public final class RollingFilingWindows {
    private RollingFilingWindows() {}

    /** Starts a rolling filing window in status open. */
    public static RollingFilingWindow newRollingFilingWindow(String code, String name) {
        return new RollingFilingWindow(code, name, "", 0, 0, "", 0, 0, RollingFilingWindowStatus.OPEN);
    }
}
