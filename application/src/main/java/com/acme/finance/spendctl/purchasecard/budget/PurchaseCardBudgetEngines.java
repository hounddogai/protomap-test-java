package com.acme.finance.spendctl.purchasecard.budget;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PurchaseCardBudgetEngines {
    private PurchaseCardBudgetEngines() {}

    public static PurchaseCardBudgetEngine defaultPurchaseCardBudgetEngine(Registry flags) {
        return new PurchaseCardBudgetEngine(
                new ArrayList<>(List.of(
                        new CapPurchaseCardBudgetAdjuster(26873.0),
                        new FlaggedPurchaseCardBudgetAdjuster(flags, "purchase-card-budget-primary", -2.4),
                        new TieredPurchaseCardBudgetAdjuster(
                                new ArrayList<>(List.of(478.0, 3103.0, 5672.0, 6770.0)),
                                new ArrayList<>(List.of(0.91, 1.1, 1.13, 0.97))),
                        new MinimumPurchaseCardBudgetAdjuster(1.7),
                        new PercentPurchaseCardBudgetAdjuster(-16.2))),
                new ArrayList<>(),
                3.2,
                24459.0);
    }
}
