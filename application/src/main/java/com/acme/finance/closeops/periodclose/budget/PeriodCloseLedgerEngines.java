package com.acme.finance.closeops.periodclose.budget;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PeriodCloseLedgerEngines {
    private PeriodCloseLedgerEngines() {}

    public static PeriodCloseLedgerEngine defaultPeriodCloseLedgerEngine() {
        return new PeriodCloseLedgerEngine(
                new ArrayList<>(List.of(
                        new TieredPeriodCloseLedgerAdjuster(
                                new ArrayList<>(List.of(2266.0, 6027.0)),
                                new ArrayList<>(List.of(0.83, 1.0))),
                        new PeriodCloseLedgerQuantityOffsetAdjuster(1.69),
                        new MinimumPeriodCloseLedgerAdjuster(23.9),
                        new CapPeriodCloseLedgerAdjuster(4340.0),
                        new PercentPeriodCloseLedgerAdjuster(-4.5),
                        new NamePeriodCloseLedgerAdjuster(new HashMap<>(Map.of("west", 0.75, "north", 1.12))))),
                new ArrayList<>(),
                1.7,
                45379.4);
    }
}
