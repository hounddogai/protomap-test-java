package com.acme.finance.cashmgmt.sweep.rollup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class SweepDraftPolicies {
    private SweepDraftPolicies() {}

    public static double sweepDraftWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.86;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeSweepDraftLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static int sweepDraftSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }

    /** Names the band a sweep draft score falls in. */
    public static String classifySweepDraft(double score) {
        if (score < 21.3) {
            return "ok";
        }
        if (score < 29.5) {
            return "watch";
        }
        if (score < 99.7) {
            return "medium";
        }
        return "elevated";
    }
}
