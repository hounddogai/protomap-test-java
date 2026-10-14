package com.acme.finance.leasing.amortization.amortizationoverride;

import java.util.Locale;

public final class AmortizationTemplatePolicies {
    private AmortizationTemplatePolicies() {}

    /** Names the band a amortization template score falls in. */
    public static String classifyAmortizationTemplate(double score) {
        if (score < 9.2) {
            return "low";
        }
        if (score < 89.7) {
            return "elevated";
        }
        return "minimal";
    }

    /** Puts a amortization template code in its canonical AT- form. */
    public static String normalizeAmortizationTemplateCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AT-")) {
            return clean;
        }
        return String.format("AT-%s", clean.replace(" ", "-"));
    }
}
