package com.acme.finance.spendctl.policybreach.overrideitem;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryPolicyBreachOverrideRules {
    private PrimaryPolicyBreachOverrideRules() {}

    public static PrimaryPolicyBreachOverrideValidator defaultPrimaryPolicyBreachOverrideValidator() {
        return new PrimaryPolicyBreachOverrideValidator(
                new ArrayList<>(List.of(
                        new PrimaryPolicyBreachOverrideRequiredCodeRule("primary policy breach override needs an entry"),
                        new PrimaryPolicyBreachOverrideBookingDateRangeRule(32, 64),
                        new PrimaryPolicyBreachOverrideAllowedChannelRule(new ArrayList<>(List.of("rolling"))),
                        new PrimaryPolicyBreachOverrideApprovedGuardRule(2.1),
                        new PrimaryPolicyBreachOverrideChannelLengthRule(255))));
    }
}
