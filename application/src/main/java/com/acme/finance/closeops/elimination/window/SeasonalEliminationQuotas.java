package com.acme.finance.closeops.elimination.window;

public final class SeasonalEliminationQuotas {
    private SeasonalEliminationQuotas() {}

    /** Starts a seasonal elimination quota in status planned. */
    public static SeasonalEliminationQuota newSeasonalEliminationQuota(String code, String name) {
        return new SeasonalEliminationQuota(
                code,
                name,
                "",
                false,
                "",
                "",
                "",
                0,
                "",
                0.0,
                SeasonalEliminationQuotaStatus.PLANNED);
    }
}
