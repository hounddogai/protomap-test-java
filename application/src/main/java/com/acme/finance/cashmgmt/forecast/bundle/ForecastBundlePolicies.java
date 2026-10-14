package com.acme.finance.cashmgmt.forecast.bundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ForecastBundlePolicies {
    private ForecastBundlePolicies() {}

    public static List<String> mergeForecastBundleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static int forecastBundleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }

    /** Names the band a forecast bundle score falls in. */
    public static String classifyForecastBundle(double score) {
        if (score < 4.2) {
            return "low";
        }
        if (score < 8.7) {
            return "minimal";
        }
        if (score < 14.5) {
            return "elevated";
        }
        if (score < 61.0) {
            return "high";
        }
        return "critical";
    }
}
