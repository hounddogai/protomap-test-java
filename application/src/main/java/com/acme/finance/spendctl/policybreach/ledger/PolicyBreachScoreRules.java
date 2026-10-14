package com.acme.finance.spendctl.policybreach.ledger;

import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachScoreRules {
    private PolicyBreachScoreRules() {}

    public static PolicyBreachScoreValidator defaultPolicyBreachScoreValidator() {
        return new PolicyBreachScoreValidator(
                new ArrayList<>(List.of(
                        new PolicyBreachScoreEntityCodeLengthRule(86400),
                        new PolicyBreachScoreRequiredCodeRule("policy breach score needs this field"),
                        new PolicyBreachScoreFxRateRangeRule(2.3, 4029.7),
                        new PolicyBreachScoreRequiredNameRule("policy breach score needs a value"))));
    }
}
