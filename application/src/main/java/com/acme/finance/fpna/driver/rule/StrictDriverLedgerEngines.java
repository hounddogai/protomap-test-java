package com.acme.finance.fpna.driver.rule;

import java.util.ArrayList;
import java.util.List;

public final class StrictDriverLedgerEngines {
    private StrictDriverLedgerEngines() {}

    public static StrictDriverLedgerEngine defaultStrictDriverLedgerEngine() {
        return new StrictDriverLedgerEngine(
                new ArrayList<>(List.of(
                        new CapStrictDriverLedgerAdjuster(11393.0),
                        new TieredStrictDriverLedgerAdjuster(
                                new ArrayList<>(List.of(3792.0, 8196.0, 8561.0, 9163.0)),
                                new ArrayList<>(List.of(1.18, 1.01, 1.1, 0.8))),
                        new RoundingStrictDriverLedgerAdjuster(0.5))),
                new ArrayList<>(),
                1.2,
                51990.7);
    }
}
