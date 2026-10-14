package com.acme.finance.regreport.validation.group;

import java.util.ArrayList;
import java.util.List;

public final class ValidationRuleRules {
    private ValidationRuleRules() {}

    public static ValidationRuleValidator defaultValidationRuleValidator() {
        return new ValidationRuleValidator(
                new ArrayList<>(List.of(
                        new ValidationRulePriorityRangeRule(80, 3600),
                        new ValidationRuleTaxRateRangeRule(2.6, 2130.4),
                        new ValidationRuleCodeLengthRule(80),
                        new ValidationRuleChecksumLengthRule(255),
                        new ValidationRuleAllowedInvoiceRefRule(new ArrayList<>(List.of("global", "default", "strict"))),
                        new ValidationRuleCostCenterLengthRule(3600))));
    }
}
