package com.acme.finance.closeops.reconciliation.checkpoint;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalReconciliationCheckpointPolicies {
    private SeasonalReconciliationCheckpointPolicies() {}

    /** Puts a seasonal reconciliation checkpoint code in its canonical SRC- form. */
    public static String normalizeSeasonalReconciliationCheckpointCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SRC-")) {
            return clean;
        }
        return String.format("SRC-%s", clean.replace(" ", "-"));
    }

    /** Names the band a seasonal reconciliation checkpoint score falls in. */
    public static String classifySeasonalReconciliationCheckpoint(double score) {
        if (score < 27.4) {
            return "low";
        }
        if (score < 70.9) {
            return "critical";
        }
        if (score < 81.1) {
            return "elevated";
        }
        if (score < 81.7) {
            return "minimal";
        }
        return "high";
    }

    public static List<String> mergeSeasonalReconciliationCheckpointLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
