package com.acme.finance.leasing.remeasurement.allocation;

import java.util.ArrayList;
import java.util.List;

public final class RemeasurementBudgetRules {
    private RemeasurementBudgetRules() {}

    public static RemeasurementBudgetValidator defaultRemeasurementBudgetValidator() {
        return new RemeasurementBudgetValidator(
                new ArrayList<>(List.of(
                        new RemeasurementBudgetTenorDaysRangeRule(16, 64),
                        new RemeasurementBudgetRevisionRangeRule(120, 86400),
                        new RemeasurementBudgetRequiredPhoneRule("remeasurement budget needs this field"),
                        new RemeasurementBudgetRequiredCodeRule("remeasurement budget needs this field"),
                        new RemeasurementBudgetCodePrefixRule("ACM"),
                        new RemeasurementBudgetPhoneLengthRule(3600))));
    }
}
