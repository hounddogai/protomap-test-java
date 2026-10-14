package com.acme.finance.fpna.allocation.bundle;

import java.util.ArrayList;
import java.util.List;

public final class WeightedAllocationScheduleRules {
    private WeightedAllocationScheduleRules() {}

    public static WeightedAllocationScheduleValidator defaultWeightedAllocationScheduleValidator() {
        return new WeightedAllocationScheduleValidator(
                new ArrayList<>(List.of(
                        new WeightedAllocationScheduleRequiredCodeRule("weighted allocation schedule needs an entry"),
                        new WeightedAllocationScheduleCodeLengthRule(86400),
                        new WeightedAllocationScheduleRequiredDescriptionRule("weighted allocation schedule needs a value"))));
    }
}
