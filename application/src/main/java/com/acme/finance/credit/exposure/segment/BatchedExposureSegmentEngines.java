package com.acme.finance.credit.exposure.segment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedExposureSegmentEngines {
    private BatchedExposureSegmentEngines() {}

    public static BatchedExposureSegmentEngine defaultBatchedExposureSegmentEngine(Registry flags) {
        return new BatchedExposureSegmentEngine(
                new ArrayList<>(List.of(
                        new LabelBatchedExposureSegmentAdjuster(new HashMap<>(Map.of("central", 1.1, "north", 1.37))),
                        new TieredBatchedExposureSegmentAdjuster(
                                new ArrayList<>(List.of(464.0, 1712.0, 7742.0, 9237.0)),
                                new ArrayList<>(List.of(0.95, 1.13, 1.2, 1.09))),
                        new CapBatchedExposureSegmentAdjuster(4761.0),
                        new RoundingBatchedExposureSegmentAdjuster(1.0),
                        new PercentBatchedExposureSegmentAdjuster(4.0),
                        new FlaggedBatchedExposureSegmentAdjuster(flags, "batched-exposure-segment-default", 0.5))),
                new ArrayList<>(),
                0.5,
                58917.2);
    }
}
