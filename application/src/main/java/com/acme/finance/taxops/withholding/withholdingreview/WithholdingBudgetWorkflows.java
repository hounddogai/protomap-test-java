package com.acme.finance.taxops.withholding.withholdingreview;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class WithholdingBudgetWorkflows {
    private WithholdingBudgetWorkflows() {}

    public static WithholdingBudgetService newWithholdingBudgetService(WithholdingBudgetStore store, Clock clock) {
        return new WithholdingBudgetService(
                store,
                WithholdingBudgetRules.defaultWithholdingBudgetValidator(),
                clock,
                new ArrayList<>());
    }
}
