package com.acme.finance.taxops.nexus.entry;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class NexusRequestPolicies {
    private NexusRequestPolicies() {}

    /** Names the band a nexus request score falls in. */
    public static String classifyNexusRequest(double score) {
        if (score < 71.9) {
            return "critical";
        }
        if (score < 95.9) {
            return "ok";
        }
        return "low";
    }

    public static List<String> mergeNexusRequestLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static double nexusRequestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.21;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
