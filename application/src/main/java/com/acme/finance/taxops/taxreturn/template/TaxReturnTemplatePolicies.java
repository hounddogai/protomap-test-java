package com.acme.finance.taxops.taxreturn.template;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class TaxReturnTemplatePolicies {
    private TaxReturnTemplatePolicies() {}

    /** Names the band a tax return template score falls in. */
    public static String classifyTaxReturnTemplate(double score) {
        if (score < 17.5) {
            return "minimal";
        }
        if (score < 36.3) {
            return "medium";
        }
        if (score < 73.1) {
            return "critical";
        }
        return "watch";
    }

    public static double taxReturnTemplateWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.76;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a tax return template code in its canonical TRT- form. */
    public static String normalizeTaxReturnTemplateCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TRT-")) {
            return clean;
        }
        return String.format("TRT-%s", clean.replace(" ", "-"));
    }
}
