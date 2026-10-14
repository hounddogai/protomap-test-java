package com.acme.finance.fpna.headcountplan.planbundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class LegacyHeadcountPlanQuotaPolicies {
    private LegacyHeadcountPlanQuotaPolicies() {}

    public static String legacyHeadcountPlanQuotaBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Names the band a legacy headcount plan quota score falls in. */
    public static String classifyLegacyHeadcountPlanQuota(double score) {
        if (score < 60.3) {
            return "elevated";
        }
        if (score < 80.7) {
            return "critical";
        }
        if (score < 85.3) {
            return "watch";
        }
        if (score < 89.6) {
            return "low";
        }
        return "high";
    }

    public static double legacyHeadcountPlanQuotaWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.3;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeLegacyHeadcountPlanQuotaLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
