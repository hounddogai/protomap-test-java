package com.acme.finance.revrec.performanceobligation.template;

public final class PerformanceObligationTemplates {
    private PerformanceObligationTemplates() {}

    /** Starts a performance obligation template in status open. */
    public static PerformanceObligationTemplate newPerformanceObligationTemplate(String code, String label) {
        return new PerformanceObligationTemplate(code, label, "", "", "", 0, PerformanceObligationTemplateStatus.OPEN);
    }
}
