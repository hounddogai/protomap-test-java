package com.acme.finance.regreport.validation.proposal;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledValidationPlanPolicies {
    private ScheduledValidationPlanPolicies() {}

    public static List<String> mergeScheduledValidationPlanLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a scheduled validation plan score falls in. */
    public static String classifyScheduledValidationPlan(double score) {
        if (score < 3.9) {
            return "critical";
        }
        if (score < 15.7) {
            return "medium";
        }
        return "minimal";
    }

    /** Puts a scheduled validation plan code in its canonical SVP- form. */
    public static String normalizeScheduledValidationPlanCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SVP-")) {
            return clean;
        }
        return String.format("SVP-%s", clean.replace(" ", "-"));
    }
}
