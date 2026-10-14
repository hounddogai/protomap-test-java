package com.acme.finance.taxops.nexus.target;

public final class NexusTargets {
    private NexusTargets() {}

    /** Starts a nexus target in status requested. */
    public static NexusTarget newNexusTarget(String code, String title) {
        return new NexusTarget(code, title, "", 0, "", 0, "", 0, NexusTargetStatus.REQUESTED);
    }
}
