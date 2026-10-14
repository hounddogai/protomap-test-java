package com.acme.finance.closeops.periodclose.window;

import java.util.ArrayList;
import java.util.List;

public final class PeriodCloseExceptionEngines {
    private PeriodCloseExceptionEngines() {}

    public static PeriodCloseExceptionEngine defaultPeriodCloseExceptionEngine() {
        return new PeriodCloseExceptionEngine(
                new ArrayList<>(List.of(
                        new PercentPeriodCloseExceptionAdjuster(-16.3),
                        new PeriodCloseExceptionAttemptsOffsetAdjuster(0.09),
                        new MinimumPeriodCloseExceptionAdjuster(15.1))),
                new ArrayList<>(),
                4.6,
                97049.0);
    }
}
