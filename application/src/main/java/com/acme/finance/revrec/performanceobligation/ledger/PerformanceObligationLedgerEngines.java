package com.acme.finance.revrec.performanceobligation.ledger;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PerformanceObligationLedgerEngines {
    private PerformanceObligationLedgerEngines() {}

    public static PerformanceObligationLedgerEngine defaultPerformanceObligationLedgerEngine(Registry flags) {
        return new PerformanceObligationLedgerEngine(
                new ArrayList<>(List.of(
                        new FlaggedPerformanceObligationLedgerAdjuster(flags, "performance-obligation-ledger-weighted", 9.9),
                        new MinimumPerformanceObligationLedgerAdjuster(27.0),
                        new PercentPerformanceObligationLedgerAdjuster(-0.3),
                        new CapPerformanceObligationLedgerAdjuster(39954.0),
                        new PerformanceObligationLedgerQuantityOffsetAdjuster(0.39),
                        new SegmentPerformanceObligationLedgerAdjuster(
                                new HashMap<>(Map.of("online", 0.85, "west", 1.01, "south", 0.88))))),
                new ArrayList<>(),
                1.6,
                51173.6);
    }
}
