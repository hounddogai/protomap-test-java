package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class SweepReservationPolicies {
    private SweepReservationPolicies() {}

    public static int sweepReservationSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }

    public static List<String> mergeSweepReservationLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static double sweepReservationWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.75;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a sweep reservation score falls in. */
    public static String classifySweepReservation(double score) {
        if (score < 65.5) {
            return "elevated";
        }
        if (score < 66.7) {
            return "ok";
        }
        if (score < 85.0) {
            return "high";
        }
        if (score < 90.7) {
            return "minimal";
        }
        return "low";
    }
}
