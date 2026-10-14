package com.acme.finance.regreport.template.plan;

public final class TemplateEstimates {
    private TemplateEstimates() {}

    /** Starts a template estimate in status planned. */
    public static TemplateEstimate newTemplateEstimate(String code, String label) {
        return new TemplateEstimate(code, label, 0, "", 0, false, "", "", "", 0, TemplateEstimateStatus.PLANNED);
    }
}
