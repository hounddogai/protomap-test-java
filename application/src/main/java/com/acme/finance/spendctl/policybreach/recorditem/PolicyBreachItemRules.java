package com.acme.finance.spendctl.policybreach.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachItemRules {
    private PolicyBreachItemRules() {}

    public static PolicyBreachItemValidator defaultPolicyBreachItemValidator() {
        return new PolicyBreachItemValidator(
                new ArrayList<>(List.of(
                        new PolicyBreachItemRequiredCodeRule("policy breach item needs this field"),
                        new PolicyBreachItemChannelLengthRule(64),
                        new PolicyBreachItemCodeLengthRule(16))));
    }
}
