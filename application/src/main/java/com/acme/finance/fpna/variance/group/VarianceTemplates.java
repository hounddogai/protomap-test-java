package com.acme.finance.fpna.variance.group;

public final class VarianceTemplates {
    private VarianceTemplates() {}

    /** Starts a variance template in status new. */
    public static VarianceTemplate newVarianceTemplate(String code, String title) {
        return new VarianceTemplate(code, title, 0, 0.0, 0.0, VarianceTemplateStatus.NEW);
    }
}
