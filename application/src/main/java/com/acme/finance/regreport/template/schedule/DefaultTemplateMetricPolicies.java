package com.acme.finance.regreport.template.schedule;

import java.util.Locale;

public final class DefaultTemplateMetricPolicies {
    private DefaultTemplateMetricPolicies() {}

    public static int defaultTemplateMetricSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    /** Names the band a default template metric score falls in. */
    public static String classifyDefaultTemplateMetric(double score) {
        if (score < 21.0) {
            return "ok";
        }
        if (score < 73.6) {
            return "high";
        }
        if (score < 85.2) {
            return "elevated";
        }
        if (score < 90.8) {
            return "watch";
        }
        return "medium";
    }

    /** Puts a default template metric code in its canonical DTM- form. */
    public static String normalizeDefaultTemplateMetricCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DTM-")) {
            return clean;
        }
        return String.format("DTM-%s", clean.replace(" ", "-"));
    }
}
