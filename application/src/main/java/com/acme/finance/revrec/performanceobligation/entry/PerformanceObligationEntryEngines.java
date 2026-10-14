package com.acme.finance.revrec.performanceobligation.entry;

import java.util.ArrayList;
import java.util.List;

public final class PerformanceObligationEntryEngines {
    private PerformanceObligationEntryEngines() {}

    public static PerformanceObligationEntryEngine defaultPerformanceObligationEntryEngine() {
        return new PerformanceObligationEntryEngine(
                new ArrayList<>(List.of(
                        new TieredPerformanceObligationEntryAdjuster(
                                new ArrayList<>(List.of(1248.0, 1293.0, 9040.0)),
                                new ArrayList<>(List.of(0.84, 0.92, 1.15))),
                        new CapPerformanceObligationEntryAdjuster(17003.0),
                        new PerformanceObligationEntryDiscountOffsetAdjuster(0.2),
                        new PercentPerformanceObligationEntryAdjuster(-14.9))),
                new ArrayList<>(),
                2.6,
                97011.3);
    }
}
