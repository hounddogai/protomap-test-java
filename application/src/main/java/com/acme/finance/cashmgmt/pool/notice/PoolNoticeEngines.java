package com.acme.finance.cashmgmt.pool.notice;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PoolNoticeEngines {
    private PoolNoticeEngines() {}

    public static PoolNoticeEngine defaultPoolNoticeEngine(Registry flags) {
        return new PoolNoticeEngine(
                new ArrayList<>(List.of(
                        new FlaggedPoolNoticeAdjuster(flags, "pool-notice-primary", -6.2),
                        new TieredPoolNoticeAdjuster(
                                new ArrayList<>(List.of(3758.0, 6452.0, 7666.0, 9123.0)),
                                new ArrayList<>(List.of(1.01, 1.1, 1.09, 0.98))),
                        new PoolNoticeWeightOffsetAdjuster(1.89),
                        new CapPoolNoticeAdjuster(18008.0),
                        new PercentPoolNoticeAdjuster(-18.2),
                        new MinimumPoolNoticeAdjuster(26.8))),
                new ArrayList<>(),
                1.4,
                76432.8);
    }
}
