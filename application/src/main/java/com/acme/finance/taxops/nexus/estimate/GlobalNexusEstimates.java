package com.acme.finance.taxops.nexus.estimate;

public final class GlobalNexusEstimates {
    private GlobalNexusEstimates() {}

    /** Starts a global nexus estimate in status new. */
    public static GlobalNexusEstimate newGlobalNexusEstimate(String code, String title) {
        return new GlobalNexusEstimate(
                code,
                title,
                0,
                "",
                "",
                false,
                "",
                false,
                "",
                0,
                0.0,
                GlobalNexusEstimateStatus.NEW);
    }
}
