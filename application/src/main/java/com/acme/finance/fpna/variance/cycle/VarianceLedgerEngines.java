package com.acme.finance.fpna.variance.cycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class VarianceLedgerEngines {
    private VarianceLedgerEngines() {}

    public static VarianceLedgerEngine defaultVarianceLedgerEngine() {
        return new VarianceLedgerEngine(
                new ArrayList<>(List.of(
                        new VarianceLedgerWindowDaysOffsetAdjuster(1.92),
                        new TieredVarianceLedgerAdjuster(
                                new ArrayList<>(List.of(3022.0, 5255.0, 7958.0, 8498.0)),
                                new ArrayList<>(List.of(0.8, 1.04, 1.12, 0.98))),
                        new SegmentVarianceLedgerAdjuster(new HashMap<>(Map.of("retail", 1.35, "online", 0.93, "east", 0.83))),
                        new PercentVarianceLedgerAdjuster(10.7))),
                new ArrayList<>(),
                4.6,
                88079.4);
    }
}
