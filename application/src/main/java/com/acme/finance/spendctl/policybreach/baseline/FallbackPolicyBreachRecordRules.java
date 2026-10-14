package com.acme.finance.spendctl.policybreach.baseline;

import java.util.ArrayList;
import java.util.List;

public final class FallbackPolicyBreachRecordRules {
    private FallbackPolicyBreachRecordRules() {}

    public static FallbackPolicyBreachRecordValidator defaultFallbackPolicyBreachRecordValidator() {
        return new FallbackPolicyBreachRecordValidator(
                new ArrayList<>(List.of(
                        new FallbackPolicyBreachRecordRequiredCodeRule("fallback policy breach record needs this field"),
                        new FallbackPolicyBreachRecordCodeLengthRule(16),
                        new FallbackPolicyBreachRecordSequenceRangeRule(120, 3600),
                        new FallbackPolicyBreachRecordVersionRangeRule(120, 3600),
                        new FallbackPolicyBreachRecordUnitLengthRule(32),
                        new FallbackPolicyBreachRecordCodePrefixRule("OPS"))));
    }
}
