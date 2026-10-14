package com.acme.finance.leasing.rightofuse.preference;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledRightOfUseAllocationRules {
    private ScheduledRightOfUseAllocationRules() {}

    public static ScheduledRightOfUseAllocationValidator defaultScheduledRightOfUseAllocationValidator() {
        return new ScheduledRightOfUseAllocationValidator(
                new ArrayList<>(List.of(
                        new ScheduledRightOfUseAllocationRequiredCodeRule("scheduled right of use allocation needs this field"),
                        new ScheduledRightOfUseAllocationGraceDaysRangeRule(80, 120),
                        new ScheduledRightOfUseAllocationLimitRangeRule(80, 1000),
                        new ScheduledRightOfUseAllocationCodePrefixRule("X"))));
    }
}
