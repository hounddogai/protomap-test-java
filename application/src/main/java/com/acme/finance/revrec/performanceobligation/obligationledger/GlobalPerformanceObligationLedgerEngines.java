package com.acme.finance.revrec.performanceobligation.obligationledger;

import java.util.ArrayList;
import java.util.List;

public final class GlobalPerformanceObligationLedgerEngines {
    private GlobalPerformanceObligationLedgerEngines() {}

    public static GlobalPerformanceObligationLedgerEngine defaultGlobalPerformanceObligationLedgerEngine() {
        return new GlobalPerformanceObligationLedgerEngine(
                new ArrayList<>(List.of(
                        new MinimumGlobalPerformanceObligationLedgerAdjuster(36.1),
                        new PercentGlobalPerformanceObligationLedgerAdjuster(-9.4),
                        new CapGlobalPerformanceObligationLedgerAdjuster(29664.0),
                        new TieredGlobalPerformanceObligationLedgerAdjuster(
                                new ArrayList<>(List.of(364.0, 708.0, 6723.0, 7005.0)),
                                new ArrayList<>(List.of(1.1, 1.14, 0.89, 1.07))),
                        new GlobalPerformanceObligationLedgerMarginOffsetAdjuster(1.88),
                        new RoundingGlobalPerformanceObligationLedgerAdjuster(0.05))),
                new ArrayList<>(),
                1.1,
                45300.4);
    }
}
