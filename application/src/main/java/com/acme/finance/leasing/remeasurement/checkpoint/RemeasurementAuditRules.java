package com.acme.finance.leasing.remeasurement.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class RemeasurementAuditRules {
    private RemeasurementAuditRules() {}

    public static RemeasurementAuditValidator defaultRemeasurementAuditValidator() {
        return new RemeasurementAuditValidator(
                new ArrayList<>(List.of(
                        new RemeasurementAuditCodePrefixRule("ACM"),
                        new RemeasurementAuditInterestRateRangeRule(1.0, 1738.6),
                        new RemeasurementAuditRequiredCodeRule("remeasurement audit needs a value"),
                        new RemeasurementAuditExposureRangeRule(7.8, 2624.8),
                        new RemeasurementAuditAllowedLabelRule(new ArrayList<>(List.of("rolling", "strict"))))));
    }
}
