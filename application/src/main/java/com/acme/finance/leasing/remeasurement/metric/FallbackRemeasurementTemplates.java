package com.acme.finance.leasing.remeasurement.metric;

import java.util.ArrayList;

public final class FallbackRemeasurementTemplates {
    private FallbackRemeasurementTemplates() {}

    /** Starts a fallback remeasurement template in status open. */
    public static FallbackRemeasurementTemplate newFallbackRemeasurementTemplate(String code, String label) {
        return new FallbackRemeasurementTemplate(
                code,
                label,
                new ArrayList<>(),
                "",
                "",
                0.0,
                FallbackRemeasurementTemplateStatus.OPEN);
    }
}
