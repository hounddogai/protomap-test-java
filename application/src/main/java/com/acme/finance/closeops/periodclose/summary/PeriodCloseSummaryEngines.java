package com.acme.finance.closeops.periodclose.summary;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PeriodCloseSummaryEngines {
    private PeriodCloseSummaryEngines() {}

    public static PeriodCloseSummaryEngine defaultPeriodCloseSummaryEngine(Registry flags) {
        return new PeriodCloseSummaryEngine(
                new ArrayList<>(List.of(
                        new PercentPeriodCloseSummaryAdjuster(-21.0),
                        new TieredPeriodCloseSummaryAdjuster(
                                new ArrayList<>(List.of(646.0, 1146.0, 2691.0)),
                                new ArrayList<>(List.of(1.16, 0.93, 1.02))),
                        new CapPeriodCloseSummaryAdjuster(31972.0),
                        new FlaggedPeriodCloseSummaryAdjuster(flags, "period-close-summary-fallback", -6.6),
                        new RoundingPeriodCloseSummaryAdjuster(0.5))),
                new ArrayList<>(),
                0.8,
                47303.3);
    }
}
