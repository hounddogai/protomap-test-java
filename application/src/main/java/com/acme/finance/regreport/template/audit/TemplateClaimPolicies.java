package com.acme.finance.regreport.template.audit;

import java.util.Locale;

public final class TemplateClaimPolicies {
    private TemplateClaimPolicies() {}

    /** Names the band a template claim score falls in. */
    public static String classifyTemplateClaim(double score) {
        if (score < 18.0) {
            return "watch";
        }
        if (score < 44.4) {
            return "high";
        }
        if (score < 65.6) {
            return "minimal";
        }
        if (score < 73.4) {
            return "medium";
        }
        return "low";
    }

    /** Puts a template claim code in its canonical TC- form. */
    public static String normalizeTemplateClaimCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TC-")) {
            return clean;
        }
        return String.format("TC-%s", clean.replace(" ", "-"));
    }
}
