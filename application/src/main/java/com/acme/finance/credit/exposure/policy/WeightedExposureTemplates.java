package com.acme.finance.credit.exposure.policy;

public final class WeightedExposureTemplates {
    private WeightedExposureTemplates() {}

    /** Starts a weighted exposure template in status draft. */
    public static WeightedExposureTemplate newWeightedExposureTemplate(String code, String label) {
        return new WeightedExposureTemplate(code, label, 0, 0.0, "", WeightedExposureTemplateStatus.DRAFT);
    }
}
