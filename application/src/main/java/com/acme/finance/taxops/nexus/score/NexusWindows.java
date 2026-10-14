package com.acme.finance.taxops.nexus.score;

public final class NexusWindows {
    private NexusWindows() {}

    /** Starts a nexus window in status requested. */
    public static NexusWindow newNexusWindow(String code, String title) {
        return new NexusWindow(code, title, "", 0, 0, "", 0, 0.0, 0.0, "", 0.0, NexusWindowStatus.REQUESTED);
    }
}
