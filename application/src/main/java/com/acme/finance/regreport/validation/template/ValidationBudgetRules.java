package com.acme.finance.regreport.validation.template;

import java.util.ArrayList;
import java.util.List;

public final class ValidationBudgetRules {
    private ValidationBudgetRules() {}

    public static ValidationBudgetValidator defaultValidationBudgetValidator() {
        return new ValidationBudgetValidator(
                new ArrayList<>(List.of(
                        new ValidationBudgetRequiredUnitRule("validation budget needs this field"),
                        new ValidationBudgetScoreRangeRule(1.3, 234.2),
                        new ValidationBudgetPhoneLengthRule(3600),
                        new ValidationBudgetUnitLengthRule(86400))));
    }
}
