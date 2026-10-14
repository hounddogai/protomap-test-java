package com.acme.finance.taxops.nexus.checkpoint;

public final class NexusVariances {
    private NexusVariances() {}

    /** Starts a nexus variance in status requested. */
    public static NexusVariance newNexusVariance(String code, String name) {
        return new NexusVariance(code, name, 0, "", "", NexusVarianceStatus.REQUESTED);
    }
}
