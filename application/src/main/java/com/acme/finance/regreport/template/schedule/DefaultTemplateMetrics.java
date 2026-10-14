package com.acme.finance.regreport.template.schedule;

import java.util.ArrayList;

public final class DefaultTemplateMetrics {
    private DefaultTemplateMetrics() {}

    /** Starts a default template metric in status planned. */
    public static DefaultTemplateMetric newDefaultTemplateMetric(String code, String name) {
        return new DefaultTemplateMetric(
                code,
                name,
                0.0,
                new ArrayList<>(),
                0.0,
                0.0,
                "",
                DefaultTemplateMetricStatus.PLANNED);
    }
}
