package com.acme.finance.revrec.deferral.mapping;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class AdaptiveDeferralMappingEngines {
    private AdaptiveDeferralMappingEngines() {}

    public static AdaptiveDeferralMappingEngine defaultAdaptiveDeferralMappingEngine(Registry flags) {
        return new AdaptiveDeferralMappingEngine(
                new ArrayList<>(List.of(
                        new AdaptiveDeferralMappingFloorValueOffsetAdjuster(0.4),
                        new FlaggedAdaptiveDeferralMappingAdjuster(flags, "adaptive-deferral-mapping-capped", -8.9),
                        new PercentAdaptiveDeferralMappingAdjuster(16.3),
                        new MinimumAdaptiveDeferralMappingAdjuster(28.8),
                        new RoundingAdaptiveDeferralMappingAdjuster(0.25))),
                new ArrayList<>(),
                3.4,
                67608.9);
    }
}
