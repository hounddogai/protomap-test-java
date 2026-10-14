package com.acme.finance.regreport.template.schedule;

public final class CappedTemplateMetrics {
    private CappedTemplateMetrics() {}

    /** Starts a capped template metric in status open. */
    public static CappedTemplateMetric newCappedTemplateMetric(String code, String name) {
        return new CappedTemplateMetric(code, name, 0.0, "", 0.0, 0.0, "", CappedTemplateMetricStatus.OPEN);
    }
}
