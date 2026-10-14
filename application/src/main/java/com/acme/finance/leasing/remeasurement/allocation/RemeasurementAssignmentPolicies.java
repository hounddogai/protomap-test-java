package com.acme.finance.leasing.remeasurement.allocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RemeasurementAssignmentPolicies {
    private RemeasurementAssignmentPolicies() {}

    /** Names the band a remeasurement assignment score falls in. */
    public static String classifyRemeasurementAssignment(double score) {
        if (score < 52.7) {
            return "elevated";
        }
        if (score < 71.7) {
            return "critical";
        }
        return "ok";
    }

    public static double remeasurementAssignmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.69;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a remeasurement assignment code in its canonical RA- form. */
    public static String normalizeRemeasurementAssignmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RA-")) {
            return clean;
        }
        return String.format("RA-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeRemeasurementAssignmentLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
