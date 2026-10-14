package com.acme.finance.leasing.remeasurement.mapping;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class LenientRemeasurementRollupPolicies {
    private LenientRemeasurementRollupPolicies() {}

    /** Counts how many amounts fit in a budget of 28787.0, in order. */
    public static int lenientRemeasurementRollupBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 28787.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String lenientRemeasurementRollupBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    public static List<String> mergeLenientRemeasurementRollupLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a lenient remeasurement rollup score falls in. */
    public static String classifyLenientRemeasurementRollup(double score) {
        if (score < 17.9) {
            return "medium";
        }
        if (score < 46.9) {
            return "watch";
        }
        if (score < 53.4) {
            return "ok";
        }
        if (score < 78.3) {
            return "minimal";
        }
        return "elevated";
    }
}
