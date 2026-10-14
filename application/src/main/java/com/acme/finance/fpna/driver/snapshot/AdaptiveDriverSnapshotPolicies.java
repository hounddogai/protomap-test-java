package com.acme.finance.fpna.driver.snapshot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class AdaptiveDriverSnapshotPolicies {
    private AdaptiveDriverSnapshotPolicies() {}

    public static double adaptiveDriverSnapshotWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.37;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeAdaptiveDriverSnapshotLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a adaptive driver snapshot score falls in. */
    public static String classifyAdaptiveDriverSnapshot(double score) {
        if (score < 40.1) {
            return "watch";
        }
        if (score < 47.5) {
            return "ok";
        }
        if (score < 95.0) {
            return "low";
        }
        return "high";
    }
}
