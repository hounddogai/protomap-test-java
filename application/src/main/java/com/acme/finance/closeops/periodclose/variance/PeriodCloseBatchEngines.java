package com.acme.finance.closeops.periodclose.variance;

import java.util.ArrayList;
import java.util.List;

public final class PeriodCloseBatchEngines {
    private PeriodCloseBatchEngines() {}

    public static PeriodCloseBatchEngine defaultPeriodCloseBatchEngine() {
        return new PeriodCloseBatchEngine(
                new ArrayList<>(List.of(
                        new TieredPeriodCloseBatchAdjuster(
                                new ArrayList<>(List.of(5103.0, 8644.0)),
                                new ArrayList<>(List.of(1.12, 1.01))),
                        new CapPeriodCloseBatchAdjuster(33294.0),
                        new PeriodCloseBatchCapacityOffsetAdjuster(0.98))),
                new ArrayList<>(),
                2.4,
                47331.7);
    }
}
