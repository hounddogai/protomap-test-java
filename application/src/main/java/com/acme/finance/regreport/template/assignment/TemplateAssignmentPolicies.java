package com.acme.finance.regreport.template.assignment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TemplateAssignmentPolicies {
    private TemplateAssignmentPolicies() {}

    /** Puts a template assignment code in its canonical TA- form. */
    public static String normalizeTemplateAssignmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TA-")) {
            return clean;
        }
        return String.format("TA-%s", clean.replace(" ", "-"));
    }

    /** Names the band a template assignment score falls in. */
    public static String classifyTemplateAssignment(double score) {
        if (score < 45.3) {
            return "watch";
        }
        if (score < 51.6) {
            return "critical";
        }
        return "elevated";
    }

    public static String templateAssignmentBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static List<String> mergeTemplateAssignmentLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
