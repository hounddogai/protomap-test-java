package com.acme.finance.spendctl.policybreach.mapping;

import java.util.ArrayList;
import java.util.List;

public final class LenientPolicyBreachTargetRules {
    private LenientPolicyBreachTargetRules() {}

    public static LenientPolicyBreachTargetValidator defaultLenientPolicyBreachTargetValidator() {
        return new LenientPolicyBreachTargetValidator(
                new ArrayList<>(List.of(
                        new LenientPolicyBreachTargetRequiredCodeRule("lenient policy breach target needs this field"),
                        new LenientPolicyBreachTargetCodePrefixRule("REF"),
                        new LenientPolicyBreachTargetAttemptsRangeRule(32, 64),
                        new LenientPolicyBreachTargetTagsLimitRule(16, new ArrayList<>()),
                        new LenientPolicyBreachTargetRevisionRangeRule(1000, 3600))));
    }
}
