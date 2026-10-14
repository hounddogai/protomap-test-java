package com.acme.finance.revrec.deferral.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveDeferralCheckpointEngines {
    private AdaptiveDeferralCheckpointEngines() {}

    public static AdaptiveDeferralCheckpointEngine defaultAdaptiveDeferralCheckpointEngine() {
        return new AdaptiveDeferralCheckpointEngine(
                new ArrayList<>(List.of(
                        new AdaptiveDeferralCheckpointThresholdOffsetAdjuster(0.5),
                        new TieredAdaptiveDeferralCheckpointAdjuster(
                                new ArrayList<>(List.of(767.0, 2837.0, 5345.0, 8854.0)),
                                new ArrayList<>(List.of(1.05, 1.09, 0.9, 0.96))),
                        new PercentAdaptiveDeferralCheckpointAdjuster(-16.6),
                        new MinimumAdaptiveDeferralCheckpointAdjuster(7.5),
                        new CapAdaptiveDeferralCheckpointAdjuster(16558.0))),
                new ArrayList<>(),
                1.4,
                50088.3);
    }
}
