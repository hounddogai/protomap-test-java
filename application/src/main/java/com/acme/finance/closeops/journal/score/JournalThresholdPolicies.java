package com.acme.finance.closeops.journal.score;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class JournalThresholdPolicies {
    private JournalThresholdPolicies() {}

    public static double journalThresholdWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.21;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a journal threshold score falls in. */
    public static String classifyJournalThreshold(double score) {
        if (score < 27.0) {
            return "elevated";
        }
        if (score < 36.4) {
            return "critical";
        }
        if (score < 51.9) {
            return "medium";
        }
        if (score < 54.7) {
            return "minimal";
        }
        return "high";
    }

    public static List<String> mergeJournalThresholdLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String journalThresholdBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
