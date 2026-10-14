package com.acme.finance.cashmgmt.pool.budget;

import java.util.ArrayList;
import java.util.List;

public final class PoolBudgetRules {
    private PoolBudgetRules() {}

    public static PoolBudgetValidator defaultPoolBudgetValidator() {
        return new PoolBudgetValidator(
                new ArrayList<>(List.of(
                        new PoolBudgetLabelLengthRule(1000),
                        new PoolBudgetRequiredCodeRule("pool budget needs an entry"),
                        new PoolBudgetAllowedCodeRule(new ArrayList<>(List.of("pending"))),
                        new PoolBudgetRequiredLabelRule("pool budget needs an entry"),
                        new PoolBudgetRequiredCounterpartyRule("pool budget needs a value"))));
    }
}
