package com.acme.finance.investor.distribution.target;

public final class SeasonalDistributionTargets {
    private SeasonalDistributionTargets() {}

    /** Starts a seasonal distribution target in status new. */
    public static SeasonalDistributionTarget newSeasonalDistributionTarget(String code, String title) {
        return new SeasonalDistributionTarget(
                code,
                title,
                "",
                "",
                false,
                0.0,
                0,
                "",
                false,
                0,
                0,
                SeasonalDistributionTargetStatus.NEW);
    }
}
