package com.acme.finance.spendctl.policybreach.plan;

import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachPlanRules {
    private PolicyBreachPlanRules() {}

    public static PolicyBreachPlanValidator defaultPolicyBreachPlanValidator() {
        return new PolicyBreachPlanValidator(
                new ArrayList<>(List.of(
                        new PolicyBreachPlanCodePrefixRule("OPS"),
                        new PolicyBreachPlanInvoiceRefLengthRule(32),
                        new PolicyBreachPlanStartsAtRangeRule(80, 86400),
                        new PolicyBreachPlanNameLengthRule(1000))));
    }
}
