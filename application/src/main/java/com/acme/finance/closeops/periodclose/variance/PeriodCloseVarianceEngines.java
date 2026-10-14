package com.acme.finance.closeops.periodclose.variance;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PeriodCloseVarianceEngines {
    private PeriodCloseVarianceEngines() {}

    public static PeriodCloseVarianceEngine defaultPeriodCloseVarianceEngine(Registry flags) {
        return new PeriodCloseVarianceEngine(
                new ArrayList<>(List.of(
                        new MinimumPeriodCloseVarianceAdjuster(8.1),
                        new CapPeriodCloseVarianceAdjuster(39018.0),
                        new SegmentPeriodCloseVarianceAdjuster(new HashMap<>(Map.of("online", 0.83))),
                        new PercentPeriodCloseVarianceAdjuster(-21.6),
                        new FlaggedPeriodCloseVarianceAdjuster(flags, "period-close-variance-batched", -6.7))),
                new ArrayList<>(),
                5.0,
                55975.7);
    }
}
