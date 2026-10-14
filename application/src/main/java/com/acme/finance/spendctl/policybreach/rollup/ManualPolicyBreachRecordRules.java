package com.acme.finance.spendctl.policybreach.rollup;

import java.util.ArrayList;
import java.util.List;

public final class ManualPolicyBreachRecordRules {
    private ManualPolicyBreachRecordRules() {}

    public static ManualPolicyBreachRecordValidator defaultManualPolicyBreachRecordValidator() {
        return new ManualPolicyBreachRecordValidator(
                new ArrayList<>(List.of(
                        new ManualPolicyBreachRecordGlAccountLengthRule(86400),
                        new ManualPolicyBreachRecordCodePrefixRule("X"),
                        new ManualPolicyBreachRecordRequiredNameRule("manual policy breach record needs this field"))));
    }
}
