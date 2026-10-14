package com.acme.finance.regreport.template.allocation;

import java.util.HashMap;

public final class DefaultTemplateEstimates {
    private DefaultTemplateEstimates() {}

    /** Starts a default template estimate in status draft. */
    public static DefaultTemplateEstimate newDefaultTemplateEstimate(String code, String name) {
        return new DefaultTemplateEstimate(
                code,
                name,
                false,
                0,
                0.0,
                new HashMap<>(),
                0,
                0.0,
                0.0,
                0,
                DefaultTemplateEstimateStatus.DRAFT);
    }
}
