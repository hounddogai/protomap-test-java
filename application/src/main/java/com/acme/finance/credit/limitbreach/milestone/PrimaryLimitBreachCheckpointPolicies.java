package com.acme.finance.credit.limitbreach.milestone;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PrimaryLimitBreachCheckpointPolicies {
    private PrimaryLimitBreachCheckpointPolicies() {}

    public static double primaryLimitBreachCheckpointWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.39;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String primaryLimitBreachCheckpointBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static List<String> mergePrimaryLimitBreachCheckpointLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a primary limit breach checkpoint score falls in. */
    public static String classifyPrimaryLimitBreachCheckpoint(double score) {
        if (score < 11.7) {
            return "low";
        }
        if (score < 41.9) {
            return "minimal";
        }
        return "watch";
    }
}
