package com.acme.finance.fpna.allocation.mapping;

import java.util.ArrayList;
import java.util.List;

public final class RegionalAllocationSegmentEngines {
    private RegionalAllocationSegmentEngines() {}

    public static RegionalAllocationSegmentEngine defaultRegionalAllocationSegmentEngine() {
        return new RegionalAllocationSegmentEngine(
                new ArrayList<>(List.of(
                        new CapRegionalAllocationSegmentAdjuster(28203.0),
                        new RoundingRegionalAllocationSegmentAdjuster(0.25),
                        new TieredRegionalAllocationSegmentAdjuster(
                                new ArrayList<>(List.of(680.0, 842.0, 7318.0)),
                                new ArrayList<>(List.of(0.97, 0.97, 1.03))))),
                new ArrayList<>(),
                0.7,
                39599.6);
    }
}
