package com.acme.finance.investor.distribution.profile;

public final class AdaptiveDistributionCheckpoints {
    private AdaptiveDistributionCheckpoints() {}

    /** Starts a adaptive distribution checkpoint in status planned. */
    public static AdaptiveDistributionCheckpoint newAdaptiveDistributionCheckpoint(String code, String title) {
        return new AdaptiveDistributionCheckpoint(
                code,
                title,
                0.0,
                "",
                0.0,
                "",
                0.0,
                0,
                0,
                0.0,
                0.0,
                AdaptiveDistributionCheckpointStatus.PLANNED);
    }
}
