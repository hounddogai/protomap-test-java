package com.acme.finance.leasing.remeasurement.mapping;

import java.util.ArrayList;
import java.util.List;

public final class RemeasurementCheckpointRules {
    private RemeasurementCheckpointRules() {}

    public static RemeasurementCheckpointValidator defaultRemeasurementCheckpointValidator() {
        return new RemeasurementCheckpointValidator(
                new ArrayList<>(List.of(
                        new RemeasurementCheckpointCodeLengthRule(1000),
                        new RemeasurementCheckpointChecksumLengthRule(120),
                        new RemeasurementCheckpointRequiredCodeRule("remeasurement checkpoint needs a value"))));
    }
}
