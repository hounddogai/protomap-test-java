package com.acme.finance.fpna.headcountplan.target;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class FallbackHeadcountPlanSlotPolicies {
    private FallbackHeadcountPlanSlotPolicies() {}

    public static double fallbackHeadcountPlanSlotWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.21;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int fallbackHeadcountPlanSlotSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }

    public static List<String> mergeFallbackHeadcountPlanSlotLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a fallback headcount plan slot score falls in. */
    public static String classifyFallbackHeadcountPlanSlot(double score) {
        if (score < 42.3) {
            return "minimal";
        }
        if (score < 81.5) {
            return "elevated";
        }
        return "high";
    }
}
