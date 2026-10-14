package com.acme.finance.regreport.template.schedule;

public final class TemplateMetrics {
    private TemplateMetrics() {}

    /** Starts a template metric in status planned. */
    public static TemplateMetric newTemplateMetric(String code, String name) {
        return new TemplateMetric(code, name, 0.0, "", 0, "", 0.0, "", TemplateMetricStatus.PLANNED);
    }
}
