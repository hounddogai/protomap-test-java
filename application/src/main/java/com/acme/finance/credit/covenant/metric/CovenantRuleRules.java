package com.acme.finance.credit.covenant.metric;

import java.util.ArrayList;
import java.util.List;

public final class CovenantRuleRules {
    private CovenantRuleRules() {}

    public static CovenantRuleValidator defaultCovenantRuleValidator() {
        return new CovenantRuleValidator(
                new ArrayList<>(List.of(
                        new CovenantRuleOwnerIdLengthRule(80),
                        new CovenantRuleAllowedGlAccountRule(new ArrayList<>(List.of("default", "adaptive", "manual"))),
                        new CovenantRuleBudgetRangeRule(2.3, 2255.0),
                        new CovenantRuleTitleLengthRule(86400),
                        new CovenantRulePrincipalRangeRule(5.1, 1018.5))));
    }
}
