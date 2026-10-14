package com.acme.finance.leasing.lease.milestone;

import java.util.ArrayList;
import java.util.List;

public final class LeaseLedgerEngines {
    private LeaseLedgerEngines() {}

    public static LeaseLedgerEngine defaultLeaseLedgerEngine() {
        return new LeaseLedgerEngine(
                new ArrayList<>(List.of(
                        new CapLeaseLedgerAdjuster(36289.0),
                        new RoundingLeaseLedgerAdjuster(0.25),
                        new PercentLeaseLedgerAdjuster(-21.2))),
                new ArrayList<>(),
                1.6,
                37001.2);
    }
}
