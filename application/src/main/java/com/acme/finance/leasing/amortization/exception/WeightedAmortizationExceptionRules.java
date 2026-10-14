package com.acme.finance.leasing.amortization.exception;

import java.util.ArrayList;
import java.util.List;

public final class WeightedAmortizationExceptionRules {
    private WeightedAmortizationExceptionRules() {}

    public static WeightedAmortizationExceptionValidator defaultWeightedAmortizationExceptionValidator() {
        return new WeightedAmortizationExceptionValidator(
                new ArrayList<>(List.of(
                        new WeightedAmortizationExceptionOwnerIdLengthRule(16),
                        new WeightedAmortizationExceptionRequiredOwnerIdRule("weighted amortization exception needs this field"),
                        new WeightedAmortizationExceptionAllowedPhoneRule(new ArrayList<>()))));
    }
}
