package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class SeasonalPerformanceObligationBundlePolicies {
    private SeasonalPerformanceObligationBundlePolicies() {}

    public static List<String> mergeSeasonalPerformanceObligationBundleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a seasonal performance obligation bundle score falls in. */
    public static String classifySeasonalPerformanceObligationBundle(double score) {
        if (score < 41.6) {
            return "watch";
        }
        if (score < 90.3) {
            return "critical";
        }
        return "elevated";
    }

    public static String seasonalPerformanceObligationBundleBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
