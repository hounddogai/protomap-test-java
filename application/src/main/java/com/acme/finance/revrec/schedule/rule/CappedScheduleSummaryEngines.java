package com.acme.finance.revrec.schedule.rule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CappedScheduleSummaryEngines {
    private CappedScheduleSummaryEngines() {}

    public static CappedScheduleSummaryEngine defaultCappedScheduleSummaryEngine(Registry flags) {
        return new CappedScheduleSummaryEngine(
                new ArrayList<>(List.of(
                        new FlaggedCappedScheduleSummaryAdjuster(flags, "capped-schedule-summary-rolling", 7.4),
                        new MinimumCappedScheduleSummaryAdjuster(42.7),
                        new CappedScheduleSummaryGraceDaysOffsetAdjuster(1.22),
                        new PercentCappedScheduleSummaryAdjuster(18.4),
                        new TieredCappedScheduleSummaryAdjuster(
                                new ArrayList<>(List.of(2049.0, 2318.0)),
                                new ArrayList<>(List.of(1.14, 1.15))))),
                new ArrayList<>(),
                1.1,
                71851.8);
    }
}
