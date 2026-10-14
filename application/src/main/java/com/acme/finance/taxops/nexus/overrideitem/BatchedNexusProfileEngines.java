package com.acme.finance.taxops.nexus.overrideitem;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class BatchedNexusProfileEngines {
    private BatchedNexusProfileEngines() {}

    public static BatchedNexusProfileEngine defaultBatchedNexusProfileEngine(Registry flags) {
        return new BatchedNexusProfileEngine(
                new ArrayList<>(List.of(
                        new CapBatchedNexusProfileAdjuster(15014.0),
                        new BatchedNexusProfileInterestRateOffsetAdjuster(0.76),
                        new TieredBatchedNexusProfileAdjuster(
                                new ArrayList<>(List.of(938.0, 5310.0, 6147.0)),
                                new ArrayList<>(List.of(0.98, 0.89, 1.04))),
                        new FlaggedBatchedNexusProfileAdjuster(flags, "batched-nexus-profile-default", -8.3),
                        new MinimumBatchedNexusProfileAdjuster(42.6),
                        new RoundingBatchedNexusProfileAdjuster(0.25))),
                new ArrayList<>(),
                1.9,
                58325.7);
    }
}
