package com.acme.finance.leasing.lease.bundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class LeaseBatchPolicies {
    private LeaseBatchPolicies() {}

    /** Names the band a lease batch score falls in. */
    public static String classifyLeaseBatch(double score) {
        if (score < 9.8) {
            return "high";
        }
        if (score < 43.0) {
            return "medium";
        }
        return "elevated";
    }

    public static List<String> mergeLeaseBatchLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String leaseBatchBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
