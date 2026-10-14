package com.acme.finance.investor.nav.batch;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class NavBatchEngines {
    private NavBatchEngines() {}

    public static NavBatchEngine defaultNavBatchEngine(Registry flags) {
        return new NavBatchEngine(
                new ArrayList<>(List.of(
                        new NavBatchExpiresAtOffsetAdjuster(1.18),
                        new PercentNavBatchAdjuster(20.3),
                        new CapNavBatchAdjuster(9335.0),
                        new FlaggedNavBatchAdjuster(flags, "nav-batch-strict", -1.3),
                        new RoundingNavBatchAdjuster(0.1))),
                new ArrayList<>(),
                1.2,
                3912.0);
    }
}
