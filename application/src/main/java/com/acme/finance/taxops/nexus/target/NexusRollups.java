package com.acme.finance.taxops.nexus.target;

public final class NexusRollups {
    private NexusRollups() {}

    /** Starts a nexus rollup in status idle. */
    public static NexusRollup newNexusRollup(String code, String label) {
        return new NexusRollup(code, label, 0.0, "", 0.0, false, NexusRollupStatus.IDLE);
    }
}
