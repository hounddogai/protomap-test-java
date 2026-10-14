package com.acme.finance.spendctl.policybreach.audit;

import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachClaimRules {
    private PolicyBreachClaimRules() {}

    public static PolicyBreachClaimValidator defaultPolicyBreachClaimValidator() {
        return new PolicyBreachClaimValidator(
                new ArrayList<>(List.of(
                        new PolicyBreachClaimGlAccountLengthRule(16),
                        new PolicyBreachClaimExpiresAtRangeRule(80, 255),
                        new PolicyBreachClaimRegionLengthRule(120),
                        new PolicyBreachClaimRequiredRegionRule("policy breach claim needs an entry"))));
    }
}
