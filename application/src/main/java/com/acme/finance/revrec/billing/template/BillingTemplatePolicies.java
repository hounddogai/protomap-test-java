package com.acme.finance.revrec.billing.template;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BillingTemplatePolicies {
    private BillingTemplatePolicies() {}

    /** Names the band a billing template score falls in. */
    public static String classifyBillingTemplate(double score) {
        if (score < 74.0) {
            return "ok";
        }
        if (score < 79.0) {
            return "low";
        }
        return "elevated";
    }

    public static List<String> mergeBillingTemplateLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static int billingTemplateSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }

    /** Puts a billing template code in its canonical BT- form. */
    public static String normalizeBillingTemplateCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BT-")) {
            return clean;
        }
        return String.format("BT-%s", clean.replace(" ", "-"));
    }
}
