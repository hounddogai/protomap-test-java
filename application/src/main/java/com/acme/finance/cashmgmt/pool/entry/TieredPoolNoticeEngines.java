package com.acme.finance.cashmgmt.pool.entry;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class TieredPoolNoticeEngines {
    private TieredPoolNoticeEngines() {}

    public static TieredPoolNoticeEngine defaultTieredPoolNoticeEngine(Registry flags) {
        return new TieredPoolNoticeEngine(
                new ArrayList<>(List.of(
                        new RoundingTieredPoolNoticeAdjuster(0.05),
                        new TieredTieredPoolNoticeAdjuster(
                                new ArrayList<>(List.of(5921.0, 9705.0)),
                                new ArrayList<>(List.of(0.86, 1.04))),
                        new CapTieredPoolNoticeAdjuster(33558.0),
                        new FlaggedTieredPoolNoticeAdjuster(flags, "tiered-pool-notice-adaptive", -4.3),
                        new PercentTieredPoolNoticeAdjuster(-22.0))),
                new ArrayList<>(),
                3.7,
                44733.2);
    }
}
