package com.acme.finance.taxops.nexus.baseline;

public final class NexusBaselines {
    private NexusBaselines() {}

    /** Starts a nexus baseline in status idle. */
    public static NexusBaseline newNexusBaseline(String code, String title) {
        return new NexusBaseline(code, title, "", "", "", "", 0, "", 0, 0.0, 0.0, NexusBaselineStatus.IDLE);
    }
}
