package com.acme.finance.revrec.billing.score;

import java.util.ArrayList;
import java.util.List;

public final class BillingScoreEngines {
    private BillingScoreEngines() {}

    public static BillingScoreEngine defaultBillingScoreEngine() {
        return new BillingScoreEngine(
                new ArrayList<>(List.of(
                        new PercentBillingScoreAdjuster(7.7),
                        new TieredBillingScoreAdjuster(
                                new ArrayList<>(List.of(867.0, 4622.0, 4703.0)),
                                new ArrayList<>(List.of(0.98, 0.99, 1.14))),
                        new MinimumBillingScoreAdjuster(14.7))),
                new ArrayList<>(),
                3.7,
                28473.9);
    }
}
