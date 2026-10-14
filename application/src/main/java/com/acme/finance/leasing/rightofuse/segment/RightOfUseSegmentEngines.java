package com.acme.finance.leasing.rightofuse.segment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RightOfUseSegmentEngines {
    private RightOfUseSegmentEngines() {}

    public static RightOfUseSegmentEngine defaultRightOfUseSegmentEngine() {
        return new RightOfUseSegmentEngine(
                new ArrayList<>(List.of(
                        new RightOfUseSegmentCostOffsetAdjuster(1.21),
                        new RoundingRightOfUseSegmentAdjuster(5.0),
                        new TieredRightOfUseSegmentAdjuster(
                                new ArrayList<>(List.of(2113.0, 4570.0, 6670.0, 9654.0)),
                                new ArrayList<>(List.of(0.95, 1.12, 1.19, 1.06))),
                        new MinimumRightOfUseSegmentAdjuster(43.5),
                        new LabelRightOfUseSegmentAdjuster(new HashMap<>(Map.of("south", 1.17, "online", 0.93))))),
                new ArrayList<>(),
                2.0,
                41672.1);
    }
}
