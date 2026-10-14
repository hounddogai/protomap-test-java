package com.acme.finance.fpna.variance.variancegroup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryVarianceGroupEngines {
    private PrimaryVarianceGroupEngines() {}

    public static PrimaryVarianceGroupEngine defaultPrimaryVarianceGroupEngine() {
        return new PrimaryVarianceGroupEngine(
                new ArrayList<>(List.of(
                        new PrimaryVarianceGroupCostOffsetAdjuster(0.85),
                        new SegmentPrimaryVarianceGroupAdjuster(
                                new HashMap<>(Map.of("central", 1.28, "north", 0.81, "retail", 0.95))),
                        new CapPrimaryVarianceGroupAdjuster(31535.0))),
                new ArrayList<>(),
                2.7,
                10965.4);
    }
}
