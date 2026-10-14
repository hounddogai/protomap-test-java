package com.acme.finance.closeops.periodclose.digest;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledPeriodCloseAllocationRules {
    private ScheduledPeriodCloseAllocationRules() {}

    public static ScheduledPeriodCloseAllocationValidator defaultScheduledPeriodCloseAllocationValidator() {
        return new ScheduledPeriodCloseAllocationValidator(
                new ArrayList<>(List.of(
                        new ScheduledPeriodCloseAllocationLabelLengthRule(3600),
                        new ScheduledPeriodCloseAllocationRequiredLabelRule(
                                "scheduled period close allocation needs this field"),
                        new ScheduledPeriodCloseAllocationRequiredCodeRule("scheduled period close allocation needs this field"))));
    }
}
