package com.acme.finance.leasing.remeasurement.template;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedRemeasurementLedgerEngines {
    private WeightedRemeasurementLedgerEngines() {}

    public static WeightedRemeasurementLedgerEngine defaultWeightedRemeasurementLedgerEngine(Registry flags) {
        return new WeightedRemeasurementLedgerEngine(
                new ArrayList<>(List.of(
                        new TieredWeightedRemeasurementLedgerAdjuster(
                                new ArrayList<>(List.of(855.0, 2918.0, 9638.0, 9842.0)),
                                new ArrayList<>(List.of(0.99, 0.88, 0.92, 0.86))),
                        new PercentWeightedRemeasurementLedgerAdjuster(3.6),
                        new CapWeightedRemeasurementLedgerAdjuster(20856.0),
                        new FlaggedWeightedRemeasurementLedgerAdjuster(flags, "weighted-remeasurement-ledger-lenient", 3.6),
                        new NameWeightedRemeasurementLedgerAdjuster(
                                new HashMap<>(Map.of("west", 1.04, "north", 1.07, "south", 0.98))),
                        new WeightedRemeasurementLedgerRevisionOffsetAdjuster(0.41))),
                new ArrayList<>(),
                0.2,
                10612.5);
    }
}
