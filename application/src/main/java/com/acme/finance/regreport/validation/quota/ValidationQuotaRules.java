package com.acme.finance.regreport.validation.quota;

import java.util.ArrayList;
import java.util.List;

public final class ValidationQuotaRules {
    private ValidationQuotaRules() {}

    public static ValidationQuotaValidator defaultValidationQuotaValidator() {
        return new ValidationQuotaValidator(
                new ArrayList<>(List.of(
                        new ValidationQuotaTenorDaysRangeRule(64, 86400),
                        new ValidationQuotaNameLengthRule(120),
                        new ValidationQuotaRequiredRegionRule("validation quota needs a value"),
                        new ValidationQuotaLimitRangeRule(16, 86400),
                        new ValidationQuotaGraceDaysRangeRule(255, 1000))));
    }
}
