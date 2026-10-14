package com.acme.finance.closeops.periodclose.digest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PeriodCloseSegmentEngines {
    private PeriodCloseSegmentEngines() {}

    public static PeriodCloseSegmentEngine defaultPeriodCloseSegmentEngine(Registry flags) {
        return new PeriodCloseSegmentEngine(
                new ArrayList<>(List.of(
                        new FlaggedPeriodCloseSegmentAdjuster(flags, "period-close-segment-scheduled", 8.9),
                        new PercentPeriodCloseSegmentAdjuster(-8.9),
                        new PeriodCloseSegmentQuantityOffsetAdjuster(1.62))),
                new ArrayList<>(),
                4.9,
                85473.2);
    }
}
