package com.acme.finance.spendctl.policybreach.mapping;

import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachMappingRules {
    private PolicyBreachMappingRules() {}

    public static PolicyBreachMappingValidator defaultPolicyBreachMappingValidator() {
        return new PolicyBreachMappingValidator(
                new ArrayList<>(List.of(
                        new PolicyBreachMappingInvoiceRefLengthRule(64),
                        new PolicyBreachMappingCodePrefixRule("Q"),
                        new PolicyBreachMappingRequiredLabelRule("policy breach mapping needs this field"),
                        new PolicyBreachMappingRequiredCodeRule("policy breach mapping needs a value"))));
    }
}
