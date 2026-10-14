package com.acme.finance.closeops.periodclose.closewindow;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class StrictPeriodCloseBatchEngines {
    private StrictPeriodCloseBatchEngines() {}

    public static StrictPeriodCloseBatchEngine defaultStrictPeriodCloseBatchEngine(Registry flags) {
        return new StrictPeriodCloseBatchEngine(
                new ArrayList<>(List.of(
                        new PercentStrictPeriodCloseBatchAdjuster(-16.2),
                        new StrictPeriodCloseBatchValueDateOffsetAdjuster(0.79),
                        new FlaggedStrictPeriodCloseBatchAdjuster(flags, "strict-period-close-batch-scheduled", -8.0),
                        new RoundingStrictPeriodCloseBatchAdjuster(5.0))),
                new ArrayList<>(),
                1.6,
                73156.9);
    }
}
