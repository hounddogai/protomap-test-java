package com.acme.finance.taxops.nexus.bundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class GlobalNexusCyclePolicies {
    private GlobalNexusCyclePolicies() {}

    public static double globalNexusCycleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.11;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeGlobalNexusCycleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a global nexus cycle score falls in. */
    public static String classifyGlobalNexusCycle(double score) {
        if (score < 24.4) {
            return "low";
        }
        if (score < 67.2) {
            return "ok";
        }
        if (score < 98.9) {
            return "minimal";
        }
        return "watch";
    }
}
