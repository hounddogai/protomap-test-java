package com.acme.finance.investor.allocation.item;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ManualAllocationLedgerPolicies {
    private ManualAllocationLedgerPolicies() {}

    public static String manualAllocationLedgerBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Names the band a manual allocation ledger score falls in. */
    public static String classifyManualAllocationLedger(double score) {
        if (score < 21.4) {
            return "critical";
        }
        if (score < 41.8) {
            return "elevated";
        }
        if (score < 92.9) {
            return "high";
        }
        return "ok";
    }

    public static double manualAllocationLedgerWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.88;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeManualAllocationLedgerLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
