package com.acme.finance.regreport.template.templateaudit;

import com.acme.finance.kit.numbers.Numbers;

public final class TemplateRequestPolicies {
    private TemplateRequestPolicies() {}

    /** Names the band a template request score falls in. */
    public static String classifyTemplateRequest(double score) {
        if (score < 4.2) {
            return "critical";
        }
        if (score < 15.2) {
            return "minimal";
        }
        if (score < 50.6) {
            return "high";
        }
        if (score < 63.3) {
            return "ok";
        }
        return "medium";
    }

    public static String templateRequestBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
