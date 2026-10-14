package com.acme.finance.investor.distribution.claim;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DistributionOverrideEngines {
    private DistributionOverrideEngines() {}

    public static DistributionOverrideEngine defaultDistributionOverrideEngine() {
        return new DistributionOverrideEngine(
                new ArrayList<>(List.of(
                        new CapDistributionOverrideAdjuster(30028.0),
                        new TieredDistributionOverrideAdjuster(
                                new ArrayList<>(List.of(4361.0, 7992.0)),
                                new ArrayList<>(List.of(1.0, 0.88))),
                        new ChannelDistributionOverrideAdjuster(new HashMap<>(Map.of("retail", 0.7))),
                        new MinimumDistributionOverrideAdjuster(23.9))),
                new ArrayList<>(),
                4.6,
                77924.3);
    }
}
