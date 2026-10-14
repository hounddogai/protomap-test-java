package com.acme.finance.taxops.nexus.nexusestimate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class NexusBundlePolicies {
    private NexusBundlePolicies() {}

    public static List<String> mergeNexusBundleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a nexus bundle score falls in. */
    public static String classifyNexusBundle(double score) {
        if (score < 1.8) {
            return "minimal";
        }
        if (score < 10.3) {
            return "low";
        }
        if (score < 58.1) {
            return "watch";
        }
        return "critical";
    }

    public static double nexusBundleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.78;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String nexusBundleBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
