package com.acme.finance.taxops.nexus.adjustment;

public final class NexusGroups {
    private NexusGroups() {}

    /** Starts a nexus group in status requested. */
    public static NexusGroup newNexusGroup(String code, String label) {
        return new NexusGroup(code, label, "", "", "", "", false, 0.0, NexusGroupStatus.REQUESTED);
    }
}
