package com.acme.finance.spendctl.policybreach.overrideitem;

import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachCycleRules {
    private PolicyBreachCycleRules() {}

    public static PolicyBreachCycleValidator defaultPolicyBreachCycleValidator() {
        return new PolicyBreachCycleValidator(
                new ArrayList<>(List.of(
                        new PolicyBreachCycleSequenceRangeRule(32, 80),
                        new PolicyBreachCycleNotesLengthRule(64),
                        new PolicyBreachCycleCodeLengthRule(255),
                        new PolicyBreachCycleRequiredContactEmailRule("policy breach cycle needs a value"))));
    }
}
