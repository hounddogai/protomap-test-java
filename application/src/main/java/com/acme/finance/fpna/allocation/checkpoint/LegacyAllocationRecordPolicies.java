package com.acme.finance.fpna.allocation.checkpoint;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyAllocationRecordPolicies {
    private LegacyAllocationRecordPolicies() {}

    /** Names the band a legacy allocation record score falls in. */
    public static String classifyLegacyAllocationRecord(double score) {
        if (score < 29.1) {
            return "ok";
        }
        if (score < 56.9) {
            return "elevated";
        }
        if (score < 57.6) {
            return "low";
        }
        if (score < 82.9) {
            return "high";
        }
        return "watch";
    }

    public static List<String> mergeLegacyAllocationRecordLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a legacy allocation record code in its canonical LAR- form. */
    public static String normalizeLegacyAllocationRecordCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LAR-")) {
            return clean;
        }
        return String.format("LAR-%s", clean.replace(" ", "-"));
    }

    public static int legacyAllocationRecordSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }
}
