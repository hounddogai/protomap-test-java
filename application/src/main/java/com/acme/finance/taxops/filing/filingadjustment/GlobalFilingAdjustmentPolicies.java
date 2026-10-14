package com.acme.finance.taxops.filing.filingadjustment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalFilingAdjustmentPolicies {
    private GlobalFilingAdjustmentPolicies() {}

    public static List<String> mergeGlobalFilingAdjustmentLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a global filing adjustment score falls in. */
    public static String classifyGlobalFilingAdjustment(double score) {
        if (score < 14.5) {
            return "medium";
        }
        if (score < 26.1) {
            return "elevated";
        }
        if (score < 68.1) {
            return "watch";
        }
        if (score < 99.7) {
            return "critical";
        }
        return "low";
    }

    /** Puts a global filing adjustment code in its canonical GFA- form. */
    public static String normalizeGlobalFilingAdjustmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("GFA-")) {
            return clean;
        }
        return String.format("GFA-%s", clean.replace(" ", "-"));
    }
}
