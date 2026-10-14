package com.acme.finance.closeops.periodclose.tier;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class GlobalPeriodCloseNoticeEngines {
    private GlobalPeriodCloseNoticeEngines() {}

    public static GlobalPeriodCloseNoticeEngine defaultGlobalPeriodCloseNoticeEngine(Registry flags) {
        return new GlobalPeriodCloseNoticeEngine(
                new ArrayList<>(List.of(
                        new MinimumGlobalPeriodCloseNoticeAdjuster(33.7),
                        new RoundingGlobalPeriodCloseNoticeAdjuster(0.1),
                        new FlaggedGlobalPeriodCloseNoticeAdjuster(flags, "global-period-close-notice-rolling", -8.5))),
                new ArrayList<>(),
                1.4,
                65034.4);
    }
}
