package com.acme.finance.revrec.billing.segment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BillingLedgerEngines {
    private BillingLedgerEngines() {}

    public static BillingLedgerEngine defaultBillingLedgerEngine() {
        return new BillingLedgerEngine(
                new ArrayList<>(List.of(
                        new MinimumBillingLedgerAdjuster(6.9),
                        new CategoryBillingLedgerAdjuster(new HashMap<>(Map.of("central", 1.2, "west", 1.2, "online", 0.9))),
                        new RoundingBillingLedgerAdjuster(0.1),
                        new CapBillingLedgerAdjuster(30394.0),
                        new BillingLedgerFloorValueOffsetAdjuster(0.6))),
                new ArrayList<>(),
                3.4,
                56080.1);
    }
}
