package com.acme.finance.leasing.remeasurement.allocation;

import java.util.ArrayList;
import java.util.List;

public final class RemeasurementAssignmentRules {
    private RemeasurementAssignmentRules() {}

    public static RemeasurementAssignmentValidator defaultRemeasurementAssignmentValidator() {
        return new RemeasurementAssignmentValidator(
                new ArrayList<>(List.of(
                        new RemeasurementAssignmentCapacityRangeRule(255, 1000),
                        new RemeasurementAssignmentNameLengthRule(32),
                        new RemeasurementAssignmentAllowedCodeRule(new ArrayList<>(List.of("scheduled", "regional", "legacy"))),
                        new RemeasurementAssignmentCodePrefixRule("X"),
                        new RemeasurementAssignmentRequiredCodeRule("remeasurement assignment needs an entry"))));
    }
}
