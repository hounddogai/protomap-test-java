package com.acme.finance.taxops.nexus.estimate;

public final class NexusAdjustments {
    private NexusAdjustments() {}

    /** Starts a nexus adjustment in status idle. */
    public static NexusAdjustment newNexusAdjustment(String code, String label) {
        return new NexusAdjustment(code, label, "", "", false, 0.0, NexusAdjustmentStatus.IDLE);
    }
}
