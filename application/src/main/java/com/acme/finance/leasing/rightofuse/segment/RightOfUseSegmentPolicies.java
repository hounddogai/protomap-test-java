package com.acme.finance.leasing.rightofuse.segment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RightOfUseSegmentPolicies {
    private RightOfUseSegmentPolicies() {}

    /** Puts a right of use segment code in its canonical ROUS- form. */
    public static String normalizeRightOfUseSegmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ROUS-")) {
            return clean;
        }
        return String.format("ROUS-%s", clean.replace(" ", "-"));
    }

    public static int rightOfUseSegmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }

    public static List<String> mergeRightOfUseSegmentLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a right of use segment score falls in. */
    public static String classifyRightOfUseSegment(double score) {
        if (score < 22.2) {
            return "high";
        }
        if (score < 61.2) {
            return "elevated";
        }
        if (score < 79.8) {
            return "medium";
        }
        return "low";
    }
}
