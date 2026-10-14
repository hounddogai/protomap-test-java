package com.acme.finance.taxops.nexus.overrideitem;

public final class NexusOverrides {
    private NexusOverrides() {}

    /** Starts a nexus override in status proposed. */
    public static NexusOverride newNexusOverride(String code, String name) {
        return new NexusOverride(code, name, "", 0.0, 0.0, 0, NexusOverrideStatus.PROPOSED);
    }
}
