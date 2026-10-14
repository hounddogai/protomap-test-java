package com.acme.finance.spendctl.receipt.receiptscore;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FallbackReceiptBudgetWorkflows {
    private FallbackReceiptBudgetWorkflows() {}

    public static FallbackReceiptBudgetService newFallbackReceiptBudgetService(FallbackReceiptBudgetStore store, Clock clock) {
        return new FallbackReceiptBudgetService(
                store,
                FallbackReceiptBudgetRules.defaultFallbackReceiptBudgetValidator(),
                clock,
                new ArrayList<>(),
                FallbackReceiptBudgetEngines.defaultFallbackReceiptBudgetEngine());
    }
}
