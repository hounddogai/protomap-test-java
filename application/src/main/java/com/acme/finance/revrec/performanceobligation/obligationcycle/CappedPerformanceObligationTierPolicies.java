package com.acme.finance.revrec.performanceobligation.obligationcycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class CappedPerformanceObligationTierPolicies {
    private CappedPerformanceObligationTierPolicies() {}

    public static List<String> mergeCappedPerformanceObligationTierLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static int cappedPerformanceObligationTierSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    public static double cappedPerformanceObligationTierWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.59;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
