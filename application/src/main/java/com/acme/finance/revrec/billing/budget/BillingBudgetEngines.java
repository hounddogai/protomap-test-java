package com.acme.finance.revrec.billing.budget;

import java.util.ArrayList;
import java.util.List;

public final class BillingBudgetEngines {
    private BillingBudgetEngines() {}

    public static BillingBudgetEngine defaultBillingBudgetEngine() {
        return new BillingBudgetEngine(
                new ArrayList<>(List.of(
                        new PercentBillingBudgetAdjuster(8.2),
                        new BillingBudgetDurationMinutesOffsetAdjuster(0.64),
                        new MinimumBillingBudgetAdjuster(4.1),
                        new TieredBillingBudgetAdjuster(
                                new ArrayList<>(List.of(6533.0, 9152.0)),
                                new ArrayList<>(List.of(0.95, 0.85))))),
                new ArrayList<>(),
                2.0,
                12967.7);
    }
}
