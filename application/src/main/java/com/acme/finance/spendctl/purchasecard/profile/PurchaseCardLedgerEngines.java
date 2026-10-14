package com.acme.finance.spendctl.purchasecard.profile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PurchaseCardLedgerEngines {
    private PurchaseCardLedgerEngines() {}

    public static PurchaseCardLedgerEngine defaultPurchaseCardLedgerEngine() {
        return new PurchaseCardLedgerEngine(
                new ArrayList<>(List.of(
                        new PercentPurchaseCardLedgerAdjuster(-24.1),
                        new MinimumPurchaseCardLedgerAdjuster(0.9),
                        new RoundingPurchaseCardLedgerAdjuster(1.0),
                        new SourcePurchaseCardLedgerAdjuster(new HashMap<>(Map.of("central", 0.98))))),
                new ArrayList<>(),
                0.8,
                2400.9);
    }
}
