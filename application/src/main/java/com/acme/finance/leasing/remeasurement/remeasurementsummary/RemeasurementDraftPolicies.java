package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RemeasurementDraftPolicies {
    private RemeasurementDraftPolicies() {}

    public static List<String> mergeRemeasurementDraftLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a remeasurement draft code in its canonical RD- form. */
    public static String normalizeRemeasurementDraftCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RD-")) {
            return clean;
        }
        return String.format("RD-%s", clean.replace(" ", "-"));
    }

    /** Names the band a remeasurement draft score falls in. */
    public static String classifyRemeasurementDraft(double score) {
        if (score < 4.4) {
            return "low";
        }
        if (score < 44.0) {
            return "minimal";
        }
        return "critical";
    }
}
