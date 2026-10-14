package com.acme.finance.closeops.periodclose.rollup;

import java.util.ArrayList;
import java.util.List;

public final class PeriodCloseRollupEngines {
    private PeriodCloseRollupEngines() {}

    public static PeriodCloseRollupEngine defaultPeriodCloseRollupEngine() {
        return new PeriodCloseRollupEngine(
                new ArrayList<>(List.of(
                        new CapPeriodCloseRollupAdjuster(25987.0),
                        new PercentPeriodCloseRollupAdjuster(-5.7),
                        new PeriodCloseRollupMaximumOffsetAdjuster(1.61))),
                new ArrayList<>(),
                4.7,
                6816.3);
    }
}
