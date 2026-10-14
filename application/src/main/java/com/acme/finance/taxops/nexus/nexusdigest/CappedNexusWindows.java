package com.acme.finance.taxops.nexus.nexusdigest;

public final class CappedNexusWindows {
    private CappedNexusWindows() {}

    /** Starts a capped nexus window in status new. */
    public static CappedNexusWindow newCappedNexusWindow(String code, String name) {
        return new CappedNexusWindow(code, name, "", 0, "", "", CappedNexusWindowStatus.NEW);
    }
}
