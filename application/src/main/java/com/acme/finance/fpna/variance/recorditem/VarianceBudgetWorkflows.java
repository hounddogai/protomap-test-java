package com.acme.finance.fpna.variance.recorditem;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class VarianceBudgetWorkflows {
    private VarianceBudgetWorkflows() {}

    public static VarianceBudgetService newVarianceBudgetService(VarianceBudgetStore store, Clock clock) {
        return new VarianceBudgetService(
                store,
                VarianceBudgetRules.defaultVarianceBudgetValidator(),
                clock,
                new ArrayList<>());
    }
}
