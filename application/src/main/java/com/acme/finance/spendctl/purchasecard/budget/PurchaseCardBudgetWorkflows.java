package com.acme.finance.spendctl.purchasecard.budget;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PurchaseCardBudgetWorkflows {
    private PurchaseCardBudgetWorkflows() {}

    public static PurchaseCardBudgetService newPurchaseCardBudgetService(PurchaseCardBudgetStore store, Clock clock, Registry flags) {
        return new PurchaseCardBudgetService(
                store,
                PurchaseCardBudgetRules.defaultPurchaseCardBudgetValidator(),
                clock,
                new ArrayList<>(),
                PurchaseCardBudgetEngines.defaultPurchaseCardBudgetEngine(flags));
    }
}
