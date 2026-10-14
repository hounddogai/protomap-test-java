package com.acme.finance.leasing.remeasurement.summary;

import java.util.ArrayList;
import java.util.List;

public final class RemeasurementCycleRules {
    private RemeasurementCycleRules() {}

    public static RemeasurementCycleValidator defaultRemeasurementCycleValidator() {
        return new RemeasurementCycleValidator(
                new ArrayList<>(List.of(
                        new RemeasurementCycleRequiredSourceRule("remeasurement cycle needs a value"),
                        new RemeasurementCycleBudgetRangeRule(2.5, 2534.0),
                        new RemeasurementCycleTagsLimitRule(16, new ArrayList<>(List.of("fallback", "regional"))),
                        new RemeasurementCycleSourceLengthRule(16))));
    }
}
