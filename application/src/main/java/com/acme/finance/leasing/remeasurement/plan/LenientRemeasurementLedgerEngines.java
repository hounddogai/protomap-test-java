package com.acme.finance.leasing.remeasurement.plan;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LenientRemeasurementLedgerEngines {
    private LenientRemeasurementLedgerEngines() {}

    public static LenientRemeasurementLedgerEngine defaultLenientRemeasurementLedgerEngine(Registry flags) {
        return new LenientRemeasurementLedgerEngine(
                new ArrayList<>(List.of(
                        new RoundingLenientRemeasurementLedgerAdjuster(0.5),
                        new MinimumLenientRemeasurementLedgerAdjuster(41.3),
                        new FlaggedLenientRemeasurementLedgerAdjuster(flags, "lenient-remeasurement-ledger-adaptive", 4.3),
                        new LenientRemeasurementLedgerRateOffsetAdjuster(0.18),
                        new CapLenientRemeasurementLedgerAdjuster(11382.0))),
                new ArrayList<>(),
                4.2,
                71129.4);
    }
}
