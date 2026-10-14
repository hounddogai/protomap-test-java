package com.acme.finance.revrec.performanceobligation.window;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientPerformanceObligationLedgerEngines {
    private LenientPerformanceObligationLedgerEngines() {}

    public static LenientPerformanceObligationLedgerEngine defaultLenientPerformanceObligationLedgerEngine(Registry flags) {
        return new LenientPerformanceObligationLedgerEngine(
                new ArrayList<>(List.of(
                        new MinimumLenientPerformanceObligationLedgerAdjuster(14.9),
                        new TieredLenientPerformanceObligationLedgerAdjuster(
                                new ArrayList<>(List.of(3858.0, 6943.0, 7441.0, 7746.0)),
                                new ArrayList<>(List.of(1.1, 0.83, 1.01, 1.11))),
                        new SourceLenientPerformanceObligationLedgerAdjuster(
                                new HashMap<>(Map.of("retail", 1.29, "north", 1.03))),
                        new RoundingLenientPerformanceObligationLedgerAdjuster(0.05),
                        new PercentLenientPerformanceObligationLedgerAdjuster(-23.3),
                        new FlaggedLenientPerformanceObligationLedgerAdjuster(
                                flags,
                                "lenient-performance-obligation-ledger-seasonal",
                                -4.8))),
                new ArrayList<>(),
                2.7,
                24344.6);
    }
}
