package com.acme.finance.taxops.nexus.threshold;

public final class NexusThresholds {
    private NexusThresholds() {}

    /** Starts a nexus threshold in status proposed. */
    public static NexusThreshold newNexusThreshold(String code, String label) {
        return new NexusThreshold(code, label, "", "", false, 0.0, NexusThresholdStatus.PROPOSED);
    }
}
