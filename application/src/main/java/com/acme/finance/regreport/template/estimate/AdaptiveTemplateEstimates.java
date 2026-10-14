package com.acme.finance.regreport.template.estimate;

public final class AdaptiveTemplateEstimates {
    private AdaptiveTemplateEstimates() {}

    /** Starts a adaptive template estimate in status new. */
    public static AdaptiveTemplateEstimate newAdaptiveTemplateEstimate(String code, String name) {
        return new AdaptiveTemplateEstimate(code, name, 0.0, false, "", AdaptiveTemplateEstimateStatus.NEW);
    }
}
