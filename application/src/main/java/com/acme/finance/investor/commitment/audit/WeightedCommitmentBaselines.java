package com.acme.finance.investor.commitment.audit;

public final class WeightedCommitmentBaselines {
    private WeightedCommitmentBaselines() {}

    /** Starts a weighted commitment baseline in status planned. */
    public static WeightedCommitmentBaseline newWeightedCommitmentBaseline(String code, String name) {
        return new WeightedCommitmentBaseline(
                code,
                name,
                0,
                0,
                false,
                0,
                0.0,
                "",
                0,
                0.0,
                WeightedCommitmentBaselineStatus.PLANNED);
    }
}
