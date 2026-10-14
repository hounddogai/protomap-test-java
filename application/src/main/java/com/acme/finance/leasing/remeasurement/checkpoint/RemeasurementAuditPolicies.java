package com.acme.finance.leasing.remeasurement.checkpoint;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RemeasurementAuditPolicies {
    private RemeasurementAuditPolicies() {}

    public static String remeasurementAuditBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Names the band a remeasurement audit score falls in. */
    public static String classifyRemeasurementAudit(double score) {
        if (score < 76.8) {
            return "medium";
        }
        if (score < 97.3) {
            return "high";
        }
        return "low";
    }

    public static List<String> mergeRemeasurementAuditLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a remeasurement audit code in its canonical RA- form. */
    public static String normalizeRemeasurementAuditCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RA-")) {
            return clean;
        }
        return String.format("RA-%s", clean.replace(" ", "-"));
    }
}
