package com.acme.finance.leasing.remeasurement.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class RemeasurementAdjustmentRules {
    private RemeasurementAdjustmentRules() {}

    public static RemeasurementAdjustmentValidator defaultRemeasurementAdjustmentValidator() {
        return new RemeasurementAdjustmentValidator(
                new ArrayList<>(List.of(
                        new RemeasurementAdjustmentAllowedCodeRule(new ArrayList<>(List.of("pending"))),
                        new RemeasurementAdjustmentCurrencyLengthRule(120),
                        new RemeasurementAdjustmentCodePrefixRule("ACM"),
                        new RemeasurementAdjustmentCodeLengthRule(1000))));
    }
}
