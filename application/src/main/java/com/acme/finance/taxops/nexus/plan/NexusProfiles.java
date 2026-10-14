package com.acme.finance.taxops.nexus.plan;

public final class NexusProfiles {
    private NexusProfiles() {}

    /** Starts a nexus profile in status requested. */
    public static NexusProfile newNexusProfile(String code, String label) {
        return new NexusProfile(code, label, "", false, "", 0, 0, 0, 0.0, NexusProfileStatus.REQUESTED);
    }
}
