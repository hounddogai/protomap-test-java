package com.acme.finance.taxops.nexus.budget;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class NexusQuotaPolicies {
    private NexusQuotaPolicies() {}

    public static List<String> mergeNexusQuotaLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String nexusQuotaBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Names the band a nexus quota score falls in. */
    public static String classifyNexusQuota(double score) {
        if (score < 33.2) {
            return "elevated";
        }
        if (score < 64.1) {
            return "critical";
        }
        if (score < 95.4) {
            return "medium";
        }
        if (score < 98.7) {
            return "ok";
        }
        return "high";
    }

    public static double nexusQuotaWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.85;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
