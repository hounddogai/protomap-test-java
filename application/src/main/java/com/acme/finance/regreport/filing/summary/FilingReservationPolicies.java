package com.acme.finance.regreport.filing.summary;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class FilingReservationPolicies {
    private FilingReservationPolicies() {}

    /** Names the band a filing reservation score falls in. */
    public static String classifyFilingReservation(double score) {
        if (score < 26.6) {
            return "high";
        }
        if (score < 32.8) {
            return "medium";
        }
        if (score < 37.5) {
            return "watch";
        }
        if (score < 71.9) {
            return "minimal";
        }
        return "critical";
    }

    public static double filingReservationWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.35;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeFilingReservationLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static int filingReservationSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }
}
