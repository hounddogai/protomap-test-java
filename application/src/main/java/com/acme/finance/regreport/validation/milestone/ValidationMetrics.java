package com.acme.finance.regreport.validation.milestone;

import java.util.ArrayList;

public final class ValidationMetrics {
    private ValidationMetrics() {}

    /** Starts a validation metric in status open. */
    public static ValidationMetric newValidationMetric(String code, String title) {
        return new ValidationMetric(code, title, "", 0, "", new ArrayList<>(), 0.0, "", ValidationMetricStatus.OPEN);
    }
}
