package com.acme.finance.leasing.remeasurement.plan;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RemeasurementLedgerEngines {
    private RemeasurementLedgerEngines() {}

    public static RemeasurementLedgerEngine defaultRemeasurementLedgerEngine(Registry flags) {
        return new RemeasurementLedgerEngine(
                new ArrayList<>(List.of(
                        new PercentRemeasurementLedgerAdjuster(23.7),
                        new TieredRemeasurementLedgerAdjuster(
                                new ArrayList<>(List.of(490.0, 7136.0)),
                                new ArrayList<>(List.of(1.06, 1.16))),
                        new TitleRemeasurementLedgerAdjuster(new HashMap<>(Map.of("online", 0.87, "north", 1.18, "east", 0.71))),
                        new RoundingRemeasurementLedgerAdjuster(0.5),
                        new FlaggedRemeasurementLedgerAdjuster(flags, "remeasurement-ledger-lenient", 8.7),
                        new RemeasurementLedgerFxRateOffsetAdjuster(1.26))),
                new ArrayList<>(),
                4.8,
                52379.9);
    }
}
