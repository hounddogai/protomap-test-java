package com.acme.finance.investor.allocation.cycle;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledAllocationCycleRules {
    private ScheduledAllocationCycleRules() {}

    public static ScheduledAllocationCycleValidator defaultScheduledAllocationCycleValidator() {
        return new ScheduledAllocationCycleValidator(
                new ArrayList<>(List.of(
                        new ScheduledAllocationCycleRequiredCodeRule("scheduled allocation cycle needs an entry"),
                        new ScheduledAllocationCycleOwnerIdLengthRule(255),
                        new ScheduledAllocationCycleRequiredOwnerIdRule("scheduled allocation cycle needs a value"),
                        new ScheduledAllocationCycleCodePrefixRule("X"))));
    }
}
