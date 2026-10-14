package com.acme.finance.credit.limitbreach.breachbundle;

import java.util.ArrayList;
import java.util.List;

public final class LimitBreachBudgetRules {
    private LimitBreachBudgetRules() {}

    public static LimitBreachBudgetValidator defaultLimitBreachBudgetValidator() {
        return new LimitBreachBudgetValidator(
                new ArrayList<>(List.of(
                        new LimitBreachBudgetNameLengthRule(32),
                        new LimitBreachBudgetScoreRangeRule(8.6, 3675.8),
                        new LimitBreachBudgetExpiresAtRangeRule(255, 3600))));
    }
}
