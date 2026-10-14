package com.acme.finance.spendctl.spendlimit.bundle;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledSpendLimitMilestoneRules {
    private ScheduledSpendLimitMilestoneRules() {}

    public static ScheduledSpendLimitMilestoneValidator defaultScheduledSpendLimitMilestoneValidator() {
        return new ScheduledSpendLimitMilestoneValidator(
                new ArrayList<>(List.of(
                        new ScheduledSpendLimitMilestoneNameLengthRule(86400),
                        new ScheduledSpendLimitMilestoneSegmentLengthRule(3600),
                        new ScheduledSpendLimitMilestoneRegionLengthRule(1000),
                        new ScheduledSpendLimitMilestoneThresholdRangeRule(3.0, 640.2),
                        new ScheduledSpendLimitMilestoneRequiredRegionRule("scheduled spend limit milestone needs an entry"),
                        new ScheduledSpendLimitMilestoneCodeLengthRule(86400))));
    }
}
