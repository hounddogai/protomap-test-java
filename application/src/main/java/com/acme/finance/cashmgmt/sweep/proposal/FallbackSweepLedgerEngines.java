package com.acme.finance.cashmgmt.sweep.proposal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackSweepLedgerEngines {
    private FallbackSweepLedgerEngines() {}

    public static FallbackSweepLedgerEngine defaultFallbackSweepLedgerEngine() {
        return new FallbackSweepLedgerEngine(
                new ArrayList<>(List.of(
                        new CapFallbackSweepLedgerAdjuster(1120.0),
                        new RoundingFallbackSweepLedgerAdjuster(0.05),
                        new LabelFallbackSweepLedgerAdjuster(new HashMap<>(Map.of("east", 1.09, "retail", 1.1, "south", 0.91))))),
                new ArrayList<>(),
                1.9,
                51908.7);
    }
}
