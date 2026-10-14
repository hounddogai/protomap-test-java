package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import java.util.ArrayList;
import java.util.List;

public final class RemeasurementSegmentRules {
    private RemeasurementSegmentRules() {}

    public static RemeasurementSegmentValidator defaultRemeasurementSegmentValidator() {
        return new RemeasurementSegmentValidator(
                new ArrayList<>(List.of(
                        new RemeasurementSegmentUpdatedAtRangeRule(16, 120),
                        new RemeasurementSegmentRequiredDescriptionRule("remeasurement segment needs this field"),
                        new RemeasurementSegmentRequiredCodeRule("remeasurement segment needs a value"),
                        new RemeasurementSegmentDescriptionLengthRule(120),
                        new RemeasurementSegmentCodePrefixRule("REF"))));
    }
}
