package com.acme.finance.regreport.validation.validationtemplate;

import java.util.ArrayList;

public final class WeightedValidationMetrics {
    private WeightedValidationMetrics() {}

    /** Starts a weighted validation metric in status proposed. */
    public static WeightedValidationMetric newWeightedValidationMetric(String code, String name) {
        return new WeightedValidationMetric(
                code,
                name,
                "",
                0,
                "",
                "",
                0,
                new ArrayList<>(),
                WeightedValidationMetricStatus.PROPOSED);
    }
}
