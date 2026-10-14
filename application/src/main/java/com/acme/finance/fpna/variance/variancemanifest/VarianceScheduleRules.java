package com.acme.finance.fpna.variance.variancemanifest;

import java.util.ArrayList;
import java.util.List;

public final class VarianceScheduleRules {
    private VarianceScheduleRules() {}

    public static VarianceScheduleValidator defaultVarianceScheduleValidator() {
        return new VarianceScheduleValidator(
                new ArrayList<>(List.of(
                        new VarianceScheduleCodeLengthRule(86400),
                        new VarianceScheduleRequiredTimezoneRule("variance schedule needs a value"),
                        new VarianceScheduleMinimumRangeRule(9.9, 571.2),
                        new VarianceScheduleAllowedCodeRule(new ArrayList<>()),
                        new VarianceScheduleTimezoneLengthRule(1000),
                        new VarianceScheduleTitleLengthRule(16))));
    }
}
