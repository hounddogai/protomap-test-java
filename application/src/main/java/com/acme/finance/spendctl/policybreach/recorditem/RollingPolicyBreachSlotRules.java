package com.acme.finance.spendctl.policybreach.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class RollingPolicyBreachSlotRules {
    private RollingPolicyBreachSlotRules() {}

    public static RollingPolicyBreachSlotValidator defaultRollingPolicyBreachSlotValidator() {
        return new RollingPolicyBreachSlotValidator(
                new ArrayList<>(List.of(
                        new RollingPolicyBreachSlotLimitRangeRule(64, 255),
                        new RollingPolicyBreachSlotAllowedCodeRule(new ArrayList<>(List.of("capped", "manual", "pending"))),
                        new RollingPolicyBreachSlotTitleLengthRule(255),
                        new RollingPolicyBreachSlotCodeLengthRule(3600),
                        new RollingPolicyBreachSlotCodePrefixRule("X"))));
    }
}
