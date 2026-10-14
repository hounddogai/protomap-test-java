package com.acme.finance.taxops.filing.cycle;

import java.util.ArrayList;
import java.util.List;

public final class GlobalFilingCycleEngines {
    private GlobalFilingCycleEngines() {}

    public static GlobalFilingCycleEngine defaultGlobalFilingCycleEngine() {
        return new GlobalFilingCycleEngine(
                new ArrayList<>(List.of(
                        new CapGlobalFilingCycleAdjuster(15207.0),
                        new MinimumGlobalFilingCycleAdjuster(40.8),
                        new GlobalFilingCycleInterestRateOffsetAdjuster(1.69),
                        new PercentGlobalFilingCycleAdjuster(-20.1))),
                new ArrayList<>(),
                4.5,
                8345.1);
    }
}
