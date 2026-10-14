package com.acme.finance.closeops.periodclose.rule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PeriodCloseTierEngines {
    private PeriodCloseTierEngines() {}

    public static PeriodCloseTierEngine defaultPeriodCloseTierEngine() {
        return new PeriodCloseTierEngine(
                new ArrayList<>(List.of(
                        new UnitPeriodCloseTierAdjuster(new HashMap<>(Map.of("online", 0.77, "east", 1.24, "central", 0.91))),
                        new MinimumPeriodCloseTierAdjuster(27.5),
                        new RoundingPeriodCloseTierAdjuster(0.05))),
                new ArrayList<>(),
                2.3,
                65994.5);
    }
}
