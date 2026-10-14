package com.acme.finance.cashmgmt.forecast.plan;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class RegionalForecastMilestonePolicies {
    private RegionalForecastMilestonePolicies() {}

    /** Names the band a regional forecast milestone score falls in. */
    public static String classifyRegionalForecastMilestone(double score) {
        if (score < 11.8) {
            return "critical";
        }
        if (score < 80.6) {
            return "medium";
        }
        return "ok";
    }

    public static List<String> mergeRegionalForecastMilestoneLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String regionalForecastMilestoneBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
