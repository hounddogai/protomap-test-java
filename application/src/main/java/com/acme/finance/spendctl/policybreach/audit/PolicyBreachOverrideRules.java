package com.acme.finance.spendctl.policybreach.audit;

import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachOverrideRules {
    private PolicyBreachOverrideRules() {}

    public static PolicyBreachOverrideValidator defaultPolicyBreachOverrideValidator() {
        return new PolicyBreachOverrideValidator(
                new ArrayList<>(List.of(
                        new PolicyBreachOverrideTitleLengthRule(32),
                        new PolicyBreachOverrideRateRangeRule(7.2, 1451.1),
                        new PolicyBreachOverrideCodeLengthRule(86400))));
    }
}
