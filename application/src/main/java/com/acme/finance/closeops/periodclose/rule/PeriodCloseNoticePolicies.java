package com.acme.finance.closeops.periodclose.rule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PeriodCloseNoticePolicies {
    private PeriodCloseNoticePolicies() {}

    /** Names the band a period close notice score falls in. */
    public static String classifyPeriodCloseNotice(double score) {
        if (score < 8.8) {
            return "ok";
        }
        if (score < 14.5) {
            return "low";
        }
        if (score < 43.9) {
            return "high";
        }
        if (score < 75.6) {
            return "medium";
        }
        return "minimal";
    }

    public static List<String> mergePeriodCloseNoticeLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static double periodCloseNoticeWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.69;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
