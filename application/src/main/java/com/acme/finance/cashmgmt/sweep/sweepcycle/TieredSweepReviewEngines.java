package com.acme.finance.cashmgmt.sweep.sweepcycle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredSweepReviewEngines {
    private TieredSweepReviewEngines() {}

    public static TieredSweepReviewEngine defaultTieredSweepReviewEngine(Registry flags) {
        return new TieredSweepReviewEngine(
                new ArrayList<>(List.of(
                        new CapTieredSweepReviewAdjuster(28179.0),
                        new TieredSweepReviewVersionOffsetAdjuster(1.78),
                        new ChannelTieredSweepReviewAdjuster(new HashMap<>(Map.of("west", 0.75, "retail", 0.84))),
                        new MinimumTieredSweepReviewAdjuster(24.9),
                        new FlaggedTieredSweepReviewAdjuster(flags, "tiered-sweep-review-regional", 5.2))),
                new ArrayList<>(),
                0.0,
                31088.0);
    }
}
