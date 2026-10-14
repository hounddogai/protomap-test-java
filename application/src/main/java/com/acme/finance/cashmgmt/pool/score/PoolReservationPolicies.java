package com.acme.finance.cashmgmt.pool.score;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PoolReservationPolicies {
    private PoolReservationPolicies() {}

    /** Names the band a pool reservation score falls in. */
    public static String classifyPoolReservation(double score) {
        if (score < 25.0) {
            return "minimal";
        }
        if (score < 26.5) {
            return "high";
        }
        if (score < 59.9) {
            return "critical";
        }
        if (score < 92.0) {
            return "ok";
        }
        return "watch";
    }

    public static List<String> mergePoolReservationLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
