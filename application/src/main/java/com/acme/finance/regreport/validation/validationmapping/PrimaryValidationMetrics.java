package com.acme.finance.regreport.validation.validationmapping;

public final class PrimaryValidationMetrics {
    private PrimaryValidationMetrics() {}

    /** Starts a primary validation metric in status new. */
    public static PrimaryValidationMetric newPrimaryValidationMetric(String code, String name) {
        return new PrimaryValidationMetric(
                code,
                name,
                0.0,
                0.0,
                false,
                "",
                "",
                "",
                0.0,
                PrimaryValidationMetricStatus.NEW);
    }
}
