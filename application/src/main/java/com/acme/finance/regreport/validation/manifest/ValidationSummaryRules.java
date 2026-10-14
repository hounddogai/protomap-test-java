package com.acme.finance.regreport.validation.manifest;

import java.util.ArrayList;
import java.util.List;

public final class ValidationSummaryRules {
    private ValidationSummaryRules() {}

    public static ValidationSummaryValidator defaultValidationSummaryValidator() {
        return new ValidationSummaryValidator(
                new ArrayList<>(List.of(
                        new ValidationSummaryVisibleGuardRule(16),
                        new ValidationSummaryRequiredLabelRule("validation summary needs this field"),
                        new ValidationSummaryDurationMinutesRangeRule(255, 1000),
                        new ValidationSummaryTenorDaysRangeRule(16, 86400),
                        new ValidationSummaryRequiredCodeRule("validation summary needs a value"),
                        new ValidationSummaryRequiredCostCenterRule("validation summary needs a value"))));
    }
}
