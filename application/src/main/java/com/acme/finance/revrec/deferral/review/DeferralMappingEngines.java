package com.acme.finance.revrec.deferral.review;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DeferralMappingEngines {
    private DeferralMappingEngines() {}

    public static DeferralMappingEngine defaultDeferralMappingEngine() {
        return new DeferralMappingEngine(
                new ArrayList<>(List.of(
                        new LabelDeferralMappingAdjuster(new HashMap<>(Map.of("online", 0.78, "retail", 0.92, "north", 0.87))),
                        new CapDeferralMappingAdjuster(30616.0),
                        new PercentDeferralMappingAdjuster(-6.9),
                        new TieredDeferralMappingAdjuster(
                                new ArrayList<>(List.of(767.0, 5921.0, 7625.0, 8217.0)),
                                new ArrayList<>(List.of(0.9, 0.92, 1.18, 0.86))),
                        new RoundingDeferralMappingAdjuster(0.25),
                        new MinimumDeferralMappingAdjuster(8.7))),
                new ArrayList<>(),
                0.5,
                45326.3);
    }
}
