package com.acme.finance.taxops.nexus.nexusestimate;

public final class SeasonalNexusEstimates {
    private SeasonalNexusEstimates() {}

    /** Starts a seasonal nexus estimate in status created. */
    public static SeasonalNexusEstimate newSeasonalNexusEstimate(String code, String label) {
        return new SeasonalNexusEstimate(code, label, "", "", 0, "", 0, SeasonalNexusEstimateStatus.CREATED);
    }
}
