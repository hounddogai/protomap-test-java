package com.acme.finance.revrec.schedule.allocation;

import java.util.ArrayList;
import java.util.List;

public final class ScheduleAllocationRules {
    private ScheduleAllocationRules() {}

    public static ScheduleAllocationValidator defaultScheduleAllocationValidator() {
        return new ScheduleAllocationValidator(
                new ArrayList<>(List.of(
                        new ScheduleAllocationRequiredLabelRule("schedule allocation needs this field"),
                        new ScheduleAllocationDiscountRangeRule(3.3, 3800.0),
                        new ScheduleAllocationCountryLengthRule(120))));
    }
}
