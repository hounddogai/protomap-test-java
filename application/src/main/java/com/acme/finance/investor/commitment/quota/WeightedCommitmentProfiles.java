package com.acme.finance.investor.commitment.quota;

public final class WeightedCommitmentProfiles {
    private WeightedCommitmentProfiles() {}

    /** Starts a weighted commitment profile in status planned. */
    public static WeightedCommitmentProfile newWeightedCommitmentProfile(String code, String name) {
        return new WeightedCommitmentProfile(
                code,
                name,
                "",
                0.0,
                "",
                "",
                0,
                "",
                "",
                "",
                WeightedCommitmentProfileStatus.PLANNED);
    }
}
