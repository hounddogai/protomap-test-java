package com.acme.finance.closeops.periodclose.closewindow;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PeriodCloseMilestonePolicies {
    private PeriodCloseMilestonePolicies() {}

    /** Puts a period close milestone code in its canonical PCM- form. */
    public static String normalizePeriodCloseMilestoneCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PCM-")) {
            return clean;
        }
        return String.format("PCM-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergePeriodCloseMilestoneLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a period close milestone score falls in. */
    public static String classifyPeriodCloseMilestone(double score) {
        if (score < 5.2) {
            return "critical";
        }
        if (score < 90.2) {
            return "low";
        }
        if (score < 90.5) {
            return "minimal";
        }
        return "watch";
    }
}
