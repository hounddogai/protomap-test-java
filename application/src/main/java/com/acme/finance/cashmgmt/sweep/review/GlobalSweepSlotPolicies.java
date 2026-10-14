package com.acme.finance.cashmgmt.sweep.review;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class GlobalSweepSlotPolicies {
    private GlobalSweepSlotPolicies() {}

    public static int globalSweepSlotSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    /** Names the band a global sweep slot score falls in. */
    public static String classifyGlobalSweepSlot(double score) {
        if (score < 32.8) {
            return "minimal";
        }
        if (score < 53.7) {
            return "high";
        }
        return "elevated";
    }

    public static List<String> mergeGlobalSweepSlotLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String globalSweepSlotBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
