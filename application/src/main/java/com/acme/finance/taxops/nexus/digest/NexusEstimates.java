package com.acme.finance.taxops.nexus.digest;

public final class NexusEstimates {
    private NexusEstimates() {}

    /** Starts a nexus estimate in status requested. */
    public static NexusEstimate newNexusEstimate(String code, String label) {
        return new NexusEstimate(code, label, 0, "", "", 0, "", NexusEstimateStatus.REQUESTED);
    }
}
