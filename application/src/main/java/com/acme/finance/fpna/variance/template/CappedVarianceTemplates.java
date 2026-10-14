package com.acme.finance.fpna.variance.template;

public final class CappedVarianceTemplates {
    private CappedVarianceTemplates() {}

    /** Starts a capped variance template in status draft. */
    public static CappedVarianceTemplate newCappedVarianceTemplate(String code, String label) {
        return new CappedVarianceTemplate(code, label, 0, 0.0, 0.0, "", CappedVarianceTemplateStatus.DRAFT);
    }
}
