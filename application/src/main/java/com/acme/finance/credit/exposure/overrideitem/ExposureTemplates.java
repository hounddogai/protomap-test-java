package com.acme.finance.credit.exposure.overrideitem;

public final class ExposureTemplates {
    private ExposureTemplates() {}

    /** Starts a exposure template in status requested. */
    public static ExposureTemplate newExposureTemplate(String code, String name) {
        return new ExposureTemplate(code, name, 0.0, "", 0.0, 0, 0, 0, 0, 0.0, ExposureTemplateStatus.REQUESTED);
    }
}
