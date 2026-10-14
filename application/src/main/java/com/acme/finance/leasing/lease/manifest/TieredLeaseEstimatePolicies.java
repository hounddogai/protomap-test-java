package com.acme.finance.leasing.lease.manifest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class TieredLeaseEstimatePolicies {
    private TieredLeaseEstimatePolicies() {}

    /** Names the band a tiered lease estimate score falls in. */
    public static String classifyTieredLeaseEstimate(double score) {
        if (score < 2.4) {
            return "medium";
        }
        if (score < 46.6) {
            return "minimal";
        }
        if (score < 93.6) {
            return "ok";
        }
        return "critical";
    }

    public static String tieredLeaseEstimateBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static List<String> mergeTieredLeaseEstimateLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static double tieredLeaseEstimateWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.92;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
