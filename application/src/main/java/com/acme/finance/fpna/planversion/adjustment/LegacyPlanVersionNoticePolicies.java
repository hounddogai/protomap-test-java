package com.acme.finance.fpna.planversion.adjustment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class LegacyPlanVersionNoticePolicies {
    private LegacyPlanVersionNoticePolicies() {}

    public static String legacyPlanVersionNoticeBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static List<String> mergeLegacyPlanVersionNoticeLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a legacy plan version notice score falls in. */
    public static String classifyLegacyPlanVersionNotice(double score) {
        if (score < 13.2) {
            return "critical";
        }
        if (score < 31.3) {
            return "watch";
        }
        if (score < 32.7) {
            return "low";
        }
        return "ok";
    }

    public static double legacyPlanVersionNoticeWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.09;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
