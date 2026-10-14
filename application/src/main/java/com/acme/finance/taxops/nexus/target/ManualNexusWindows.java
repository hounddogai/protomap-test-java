package com.acme.finance.taxops.nexus.target;

public final class ManualNexusWindows {
    private ManualNexusWindows() {}

    /** Starts a manual nexus window in status created. */
    public static ManualNexusWindow newManualNexusWindow(String code, String title) {
        return new ManualNexusWindow(code, title, 0, 0, false, "", "", ManualNexusWindowStatus.CREATED);
    }
}
