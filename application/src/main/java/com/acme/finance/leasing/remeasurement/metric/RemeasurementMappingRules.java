package com.acme.finance.leasing.remeasurement.metric;

import java.util.ArrayList;
import java.util.List;

public final class RemeasurementMappingRules {
    private RemeasurementMappingRules() {}

    public static RemeasurementMappingValidator defaultRemeasurementMappingValidator() {
        return new RemeasurementMappingValidator(
                new ArrayList<>(List.of(
                        new RemeasurementMappingValueDateRangeRule(80, 1000),
                        new RemeasurementMappingLabelLengthRule(255),
                        new RemeasurementMappingAllowedCodeRule(new ArrayList<>()))));
    }
}
