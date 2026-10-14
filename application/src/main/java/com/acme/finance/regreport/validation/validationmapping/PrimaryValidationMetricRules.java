package com.acme.finance.regreport.validation.validationmapping;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryValidationMetricRules {
    private PrimaryValidationMetricRules() {}

    public static PrimaryValidationMetricValidator defaultPrimaryValidationMetricValidator() {
        return new PrimaryValidationMetricValidator(
                new ArrayList<>(List.of(
                        new PrimaryValidationMetricArchivedGuardRule(0.9),
                        new PrimaryValidationMetricApprovalLimitRangeRule(5.5, 4282.8),
                        new PrimaryValidationMetricNameLengthRule(255))));
    }
}
