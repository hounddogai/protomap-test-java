package com.acme.finance.credit.exposure.segment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedExposureBundleEngines {
    private BatchedExposureBundleEngines() {}

    public static BatchedExposureBundleEngine defaultBatchedExposureBundleEngine(Registry flags) {
        return new BatchedExposureBundleEngine(
                new ArrayList<>(List.of(
                        new PercentBatchedExposureBundleAdjuster(-21.8),
                        new BatchedExposureBundleScoreOffsetAdjuster(1.31),
                        new NameBatchedExposureBundleAdjuster(
                                new HashMap<>(Map.of("south", 0.92, "central", 0.77, "east", 0.98))),
                        new TieredBatchedExposureBundleAdjuster(
                                new ArrayList<>(List.of(1785.0, 2183.0, 4425.0, 9909.0)),
                                new ArrayList<>(List.of(1.1, 1.05, 1.17, 1.13))),
                        new FlaggedBatchedExposureBundleAdjuster(flags, "batched-exposure-bundle-adaptive", 8.6),
                        new RoundingBatchedExposureBundleAdjuster(0.1))),
                new ArrayList<>(),
                1.7,
                55369.5);
    }
}
