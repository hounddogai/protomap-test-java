package com.acme.finance.leasing.renewal.policy;

import java.util.ArrayList;
import java.util.List;

public final class RollingRenewalMilestoneRules {
    private RollingRenewalMilestoneRules() {}

    public static RollingRenewalMilestoneValidator defaultRollingRenewalMilestoneValidator() {
        return new RollingRenewalMilestoneValidator(
                new ArrayList<>(List.of(
                        new RollingRenewalMilestoneRequiredNameRule("rolling renewal milestone needs this field"),
                        new RollingRenewalMilestoneAllowedEntityCodeRule(new ArrayList<>(List.of("global", "scheduled"))),
                        new RollingRenewalMilestoneDurationMinutesRangeRule(3600, 86400),
                        new RollingRenewalMilestoneNameLengthRule(16),
                        new RollingRenewalMilestoneRequiredCodeRule("rolling renewal milestone needs an entry"),
                        new RollingRenewalMilestoneCodeLengthRule(16))));
    }
}
