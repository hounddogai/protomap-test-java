package com.acme.finance.regreport.validation.budget;

import java.util.ArrayList;
import java.util.List;

public final class StrictValidationBudgetRules {
    private StrictValidationBudgetRules() {}

    public static StrictValidationBudgetValidator defaultStrictValidationBudgetValidator() {
        return new StrictValidationBudgetValidator(
                new ArrayList<>(List.of(
                        new StrictValidationBudgetAttemptsRangeRule(64, 120),
                        new StrictValidationBudgetPinnedGuardRule(3600),
                        new StrictValidationBudgetLimitRangeRule(16, 3600))));
    }
}
