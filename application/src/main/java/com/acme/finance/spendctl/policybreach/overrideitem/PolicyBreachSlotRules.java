package com.acme.finance.spendctl.policybreach.overrideitem;

import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachSlotRules {
    private PolicyBreachSlotRules() {}

    public static PolicyBreachSlotValidator defaultPolicyBreachSlotValidator() {
        return new PolicyBreachSlotValidator(
                new ArrayList<>(List.of(
                        new PolicyBreachSlotCodePrefixRule("OPS"),
                        new PolicyBreachSlotNameLengthRule(32),
                        new PolicyBreachSlotCostCenterLengthRule(16),
                        new PolicyBreachSlotRequiredTitleRule("policy breach slot needs this field"),
                        new PolicyBreachSlotCapacityRangeRule(1000, 1000),
                        new PolicyBreachSlotRequiredNameRule("policy breach slot needs a value"))));
    }
}
