package com.acme.finance.investor.nav.navcheckpoint;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedNavGroupEngines {
    private BatchedNavGroupEngines() {}

    public static BatchedNavGroupEngine defaultBatchedNavGroupEngine(Registry flags) {
        return new BatchedNavGroupEngine(
                new ArrayList<>(List.of(
                        new FlaggedBatchedNavGroupAdjuster(flags, "batched-nav-group-capped", -5.5),
                        new TitleBatchedNavGroupAdjuster(new HashMap<>(Map.of("east", 1.37, "central", 0.92))),
                        new TieredBatchedNavGroupAdjuster(
                                new ArrayList<>(List.of(1966.0, 9867.0)),
                                new ArrayList<>(List.of(0.89, 0.95))),
                        new BatchedNavGroupFloorValueOffsetAdjuster(1.55))),
                new ArrayList<>(),
                3.4,
                15005.2);
    }
}
