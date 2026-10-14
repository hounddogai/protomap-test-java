package com.acme.finance.taxops.filing.audit;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FilingPlanPolicies {
    private FilingPlanPolicies() {}

    public static List<String> mergeFilingPlanLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a filing plan code in its canonical FP- form. */
    public static String normalizeFilingPlanCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FP-")) {
            return clean;
        }
        return String.format("FP-%s", clean.replace(" ", "-"));
    }

    public static double filingPlanWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.66;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
