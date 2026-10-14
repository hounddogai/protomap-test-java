package com.acme.finance.taxops.nexus.checkpoint;

public final class TieredNexusEstimates {
    private TieredNexusEstimates() {}

    /** Starts a tiered nexus estimate in status created. */
    public static TieredNexusEstimate newTieredNexusEstimate(String code, String name) {
        return new TieredNexusEstimate(
                code,
                name,
                false,
                "",
                0.0,
                0,
                0,
                "",
                "",
                0.0,
                0.0,
                TieredNexusEstimateStatus.CREATED);
    }
}
