package com.acme.finance.investor.commitment.quota;

public final class SeasonalCommitmentQuotas {
    private SeasonalCommitmentQuotas() {}

    /** Starts a seasonal commitment quota in status planned. */
    public static SeasonalCommitmentQuota newSeasonalCommitmentQuota(String code, String label) {
        return new SeasonalCommitmentQuota(
                code,
                label,
                0,
                0.0,
                0.0,
                "",
                "",
                0,
                0.0,
                SeasonalCommitmentQuotaStatus.PLANNED);
    }
}
