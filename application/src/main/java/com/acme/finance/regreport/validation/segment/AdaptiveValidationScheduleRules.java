package com.acme.finance.regreport.validation.segment;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveValidationScheduleRules {
    private AdaptiveValidationScheduleRules() {}

    public static AdaptiveValidationScheduleValidator defaultAdaptiveValidationScheduleValidator() {
        return new AdaptiveValidationScheduleValidator(
                new ArrayList<>(List.of(
                        new AdaptiveValidationScheduleRequiredSummaryRule("adaptive validation schedule needs an entry"),
                        new AdaptiveValidationScheduleCodeLengthRule(1000),
                        new AdaptiveValidationScheduleFloorValueRangeRule(4.9, 485.7))));
    }
}
