package com.acme.finance.taxops.withholding.withholdingrule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class WithholdingSnapshotPolicies {
    private WithholdingSnapshotPolicies() {}

    /** Counts how many amounts fit in a budget of 15910.0, in order. */
    public static int withholdingSnapshotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 15910.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static List<String> mergeWithholdingSnapshotLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a withholding snapshot score falls in. */
    public static String classifyWithholdingSnapshot(double score) {
        if (score < 8.6) {
            return "elevated";
        }
        if (score < 62.8) {
            return "minimal";
        }
        return "ok";
    }

    public static String withholdingSnapshotBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
