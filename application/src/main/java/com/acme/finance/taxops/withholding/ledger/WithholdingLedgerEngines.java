package com.acme.finance.taxops.withholding.ledger;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WithholdingLedgerEngines {
    private WithholdingLedgerEngines() {}

    public static WithholdingLedgerEngine defaultWithholdingLedgerEngine() {
        return new WithholdingLedgerEngine(
                new ArrayList<>(List.of(
                        new MinimumWithholdingLedgerAdjuster(15.2),
                        new PercentWithholdingLedgerAdjuster(20.4),
                        new TieredWithholdingLedgerAdjuster(
                                new ArrayList<>(List.of(2364.0, 2488.0, 4233.0, 9395.0)),
                                new ArrayList<>(List.of(1.18, 1.15, 0.93, 0.81))),
                        new RoundingWithholdingLedgerAdjuster(1.0),
                        new NameWithholdingLedgerAdjuster(new HashMap<>(Map.of("west", 1.1))),
                        new CapWithholdingLedgerAdjuster(29847.0))),
                new ArrayList<>(),
                2.1,
                74097.0);
    }
}
