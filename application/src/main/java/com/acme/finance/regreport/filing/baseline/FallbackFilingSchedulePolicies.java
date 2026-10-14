package com.acme.finance.regreport.filing.baseline;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class FallbackFilingSchedulePolicies {
    private FallbackFilingSchedulePolicies() {}

    /** Names the band a fallback filing schedule score falls in. */
    public static String classifyFallbackFilingSchedule(double score) {
        if (score < 8.2) {
            return "low";
        }
        if (score < 26.3) {
            return "watch";
        }
        if (score < 72.1) {
            return "critical";
        }
        if (score < 96.4) {
            return "minimal";
        }
        return "ok";
    }

    public static List<String> mergeFallbackFilingScheduleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
