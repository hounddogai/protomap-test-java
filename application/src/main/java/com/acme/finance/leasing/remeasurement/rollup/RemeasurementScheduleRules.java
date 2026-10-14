package com.acme.finance.leasing.remeasurement.rollup;

import java.util.ArrayList;
import java.util.List;

public final class RemeasurementScheduleRules {
    private RemeasurementScheduleRules() {}

    public static RemeasurementScheduleValidator defaultRemeasurementScheduleValidator() {
        return new RemeasurementScheduleValidator(
                new ArrayList<>(List.of(
                        new RemeasurementScheduleReviewerLengthRule(255),
                        new RemeasurementScheduleAllowedTitleRule(new ArrayList<>(List.of("capped"))),
                        new RemeasurementScheduleNotesLengthRule(80),
                        new RemeasurementScheduleRequiredReviewerRule("remeasurement schedule needs a value"),
                        new RemeasurementScheduleCodePrefixRule("Q"))));
    }
}
