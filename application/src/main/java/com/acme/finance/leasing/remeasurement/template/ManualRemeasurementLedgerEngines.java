package com.acme.finance.leasing.remeasurement.template;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ManualRemeasurementLedgerEngines {
    private ManualRemeasurementLedgerEngines() {}

    public static ManualRemeasurementLedgerEngine defaultManualRemeasurementLedgerEngine(Registry flags) {
        return new ManualRemeasurementLedgerEngine(
                new ArrayList<>(List.of(
                        new FlaggedManualRemeasurementLedgerAdjuster(flags, "manual-remeasurement-ledger-default", -3.4),
                        new LocaleManualRemeasurementLedgerAdjuster(new HashMap<>(Map.of("south", 1.08, "west", 1.3))),
                        new RoundingManualRemeasurementLedgerAdjuster(0.5))),
                new ArrayList<>(),
                4.3,
                97684.7);
    }
}
