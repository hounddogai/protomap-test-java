package com.acme.finance.spendctl.policybreach.ledger;

import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachAdjustmentRules {
    private PolicyBreachAdjustmentRules() {}

    public static PolicyBreachAdjustmentValidator defaultPolicyBreachAdjustmentValidator() {
        return new PolicyBreachAdjustmentValidator(
                new ArrayList<>(List.of(
                        new PolicyBreachAdjustmentRequiredNameRule("policy breach adjustment needs a value"),
                        new PolicyBreachAdjustmentSequenceRangeRule(32, 3600),
                        new PolicyBreachAdjustmentRequiredCodeRule("policy breach adjustment needs a value"))));
    }
}
