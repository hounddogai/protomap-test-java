package com.acme.finance.closeops.periodclose.recorditem;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class StrictPeriodCloseSummaryEngines {
    private StrictPeriodCloseSummaryEngines() {}

    public static StrictPeriodCloseSummaryEngine defaultStrictPeriodCloseSummaryEngine(Registry flags) {
        return new StrictPeriodCloseSummaryEngine(
                new ArrayList<>(List.of(
                        new PercentStrictPeriodCloseSummaryAdjuster(-17.5),
                        new FlaggedStrictPeriodCloseSummaryAdjuster(flags, "strict-period-close-summary-primary", 1.5),
                        new TieredStrictPeriodCloseSummaryAdjuster(
                                new ArrayList<>(List.of(3145.0, 5951.0, 8762.0)),
                                new ArrayList<>(List.of(1.2, 1.1, 0.98))),
                        new MinimumStrictPeriodCloseSummaryAdjuster(36.6),
                        new CapStrictPeriodCloseSummaryAdjuster(40377.0))),
                new ArrayList<>(),
                2.9,
                60028.6);
    }
}
