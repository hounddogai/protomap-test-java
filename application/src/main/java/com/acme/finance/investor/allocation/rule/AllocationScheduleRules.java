package com.acme.finance.investor.allocation.rule;

import java.util.ArrayList;
import java.util.List;

public final class AllocationScheduleRules {
    private AllocationScheduleRules() {}

    public static AllocationScheduleValidator defaultAllocationScheduleValidator() {
        return new AllocationScheduleValidator(
                new ArrayList<>(List.of(
                        new AllocationScheduleSequenceRangeRule(32, 120),
                        new AllocationScheduleBatchSizeRangeRule(64, 255),
                        new AllocationScheduleExternalRefLengthRule(32),
                        new AllocationScheduleRequiredChannelRule("allocation schedule needs an entry"))));
    }
}
