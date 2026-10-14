package com.acme.finance.leasing.rightofuse.budget;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackRightOfUseSegmentEngines {
    private FallbackRightOfUseSegmentEngines() {}

    public static FallbackRightOfUseSegmentEngine defaultFallbackRightOfUseSegmentEngine() {
        return new FallbackRightOfUseSegmentEngine(
                new ArrayList<>(List.of(
                        new RoundingFallbackRightOfUseSegmentAdjuster(1.0),
                        new CapFallbackRightOfUseSegmentAdjuster(8281.0),
                        new MinimumFallbackRightOfUseSegmentAdjuster(37.5),
                        new RegionFallbackRightOfUseSegmentAdjuster(new HashMap<>(Map.of("south", 1.01))),
                        new FallbackRightOfUseSegmentFxRateOffsetAdjuster(1.92))),
                new ArrayList<>(),
                4.5,
                55781.1);
    }
}
