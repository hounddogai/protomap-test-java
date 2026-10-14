package com.acme.finance.fpna.variance.variancethreshold;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyVarianceClaimEngines {
    private LegacyVarianceClaimEngines() {}

    public static LegacyVarianceClaimEngine defaultLegacyVarianceClaimEngine() {
        return new LegacyVarianceClaimEngine(
                new ArrayList<>(List.of(
                        new TieredLegacyVarianceClaimAdjuster(
                                new ArrayList<>(List.of(1813.0, 2323.0)),
                                new ArrayList<>(List.of(1.18, 1.2))),
                        new MinimumLegacyVarianceClaimAdjuster(45.6),
                        new PercentLegacyVarianceClaimAdjuster(18.9),
                        new LegacyVarianceClaimInterestRateOffsetAdjuster(0.42),
                        new SegmentLegacyVarianceClaimAdjuster(new HashMap<>(Map.of("central", 1.04))),
                        new RoundingLegacyVarianceClaimAdjuster(0.25))),
                new ArrayList<>(),
                1.2,
                34229.4);
    }
}
