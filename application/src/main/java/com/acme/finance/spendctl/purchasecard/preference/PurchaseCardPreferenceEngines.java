package com.acme.finance.spendctl.purchasecard.preference;

import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardPreferenceEngines {
    private PurchaseCardPreferenceEngines() {}

    public static PurchaseCardPreferenceEngine defaultPurchaseCardPreferenceEngine() {
        return new PurchaseCardPreferenceEngine(
                new ArrayList<>(List.of(
                        new PercentPurchaseCardPreferenceAdjuster(19.4),
                        new TieredPurchaseCardPreferenceAdjuster(
                                new ArrayList<>(List.of(361.0, 2006.0, 9729.0)),
                                new ArrayList<>(List.of(0.85, 0.82, 1.03))),
                        new RoundingPurchaseCardPreferenceAdjuster(1.0),
                        new CapPurchaseCardPreferenceAdjuster(46442.0))),
                new ArrayList<>(),
                1.0,
                52796.1);
    }
}
