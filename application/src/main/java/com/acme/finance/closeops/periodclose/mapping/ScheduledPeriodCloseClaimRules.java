package com.acme.finance.closeops.periodclose.mapping;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledPeriodCloseClaimRules {
    private ScheduledPeriodCloseClaimRules() {}

    public static ScheduledPeriodCloseClaimValidator defaultScheduledPeriodCloseClaimValidator() {
        return new ScheduledPeriodCloseClaimValidator(
                new ArrayList<>(List.of(
                        new ScheduledPeriodCloseClaimCodeLengthRule(1000),
                        new ScheduledPeriodCloseClaimCodePrefixRule("OPS"),
                        new ScheduledPeriodCloseClaimCostRangeRule(5.9, 224.9))));
    }
}
