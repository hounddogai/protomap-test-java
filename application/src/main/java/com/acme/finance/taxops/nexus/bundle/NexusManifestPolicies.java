package com.acme.finance.taxops.nexus.bundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class NexusManifestPolicies {
    private NexusManifestPolicies() {}

    public static double nexusManifestWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.49;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeNexusManifestLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a nexus manifest score falls in. */
    public static String classifyNexusManifest(double score) {
        if (score < 10.6) {
            return "ok";
        }
        if (score < 50.6) {
            return "watch";
        }
        return "medium";
    }
}
