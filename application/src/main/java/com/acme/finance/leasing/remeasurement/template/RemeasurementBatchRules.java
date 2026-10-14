package com.acme.finance.leasing.remeasurement.template;

import java.util.ArrayList;
import java.util.List;

public final class RemeasurementBatchRules {
    private RemeasurementBatchRules() {}

    public static RemeasurementBatchValidator defaultRemeasurementBatchValidator() {
        return new RemeasurementBatchValidator(
                new ArrayList<>(List.of(
                        new RemeasurementBatchAllowedCodeRule(new ArrayList<>(List.of("capped", "weighted", "batched"))),
                        new RemeasurementBatchRequiredNameRule("remeasurement batch needs this field"),
                        new RemeasurementBatchVisibleGuardRule(4.4),
                        new RemeasurementBatchNameLengthRule(32),
                        new RemeasurementBatchCodePrefixRule("X"),
                        new RemeasurementBatchRequiredCodeRule("remeasurement batch needs this field"))));
    }
}
