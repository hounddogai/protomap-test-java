package com.acme.finance.credit.collateral.segment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedCollateralSegmentEngines {
    private BatchedCollateralSegmentEngines() {}

    public static BatchedCollateralSegmentEngine defaultBatchedCollateralSegmentEngine(Registry flags) {
        return new BatchedCollateralSegmentEngine(
                new ArrayList<>(List.of(
                        new NameBatchedCollateralSegmentAdjuster(new HashMap<>(Map.of("retail", 0.78))),
                        new FlaggedBatchedCollateralSegmentAdjuster(flags, "batched-collateral-segment-manual", -9.5),
                        new BatchedCollateralSegmentRevisionOffsetAdjuster(1.08))),
                new ArrayList<>(),
                0.9,
                91638.0);
    }
}
