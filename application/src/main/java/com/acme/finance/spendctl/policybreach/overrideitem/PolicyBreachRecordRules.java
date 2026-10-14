package com.acme.finance.spendctl.policybreach.overrideitem;

import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachRecordRules {
    private PolicyBreachRecordRules() {}

    public static PolicyBreachRecordValidator defaultPolicyBreachRecordValidator() {
        return new PolicyBreachRecordValidator(
                new ArrayList<>(List.of(
                        new PolicyBreachRecordArchivedGuardRule(0.8),
                        new PolicyBreachRecordCeilingRangeRule(3.5, 1709.7),
                        new PolicyBreachRecordLabelLengthRule(86400),
                        new PolicyBreachRecordOwnerIdLengthRule(32),
                        new PolicyBreachRecordCodePrefixRule("OPS"),
                        new PolicyBreachRecordRequiredOwnerIdRule("policy breach record needs a value"))));
    }
}
