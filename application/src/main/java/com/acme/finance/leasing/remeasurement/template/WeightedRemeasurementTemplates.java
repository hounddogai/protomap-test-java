package com.acme.finance.leasing.remeasurement.template;

public final class WeightedRemeasurementTemplates {
    private WeightedRemeasurementTemplates() {}

    /** Starts a weighted remeasurement template in status draft. */
    public static WeightedRemeasurementTemplate newWeightedRemeasurementTemplate(String code, String label) {
        return new WeightedRemeasurementTemplate(
                code,
                label,
                false,
                0.0,
                0,
                "",
                0,
                "",
                "",
                false,
                WeightedRemeasurementTemplateStatus.DRAFT);
    }
}
