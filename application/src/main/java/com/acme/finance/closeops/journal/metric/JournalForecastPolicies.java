package com.acme.finance.closeops.journal.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class JournalForecastPolicies {
    private JournalForecastPolicies() {}

    public static double journalForecastWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.74;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int journalForecastSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }

    public static List<String> mergeJournalForecastLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a journal forecast score falls in. */
    public static String classifyJournalForecast(double score) {
        if (score < 36.6) {
            return "minimal";
        }
        if (score < 69.6) {
            return "high";
        }
        if (score < 76.1) {
            return "ok";
        }
        return "medium";
    }
}
