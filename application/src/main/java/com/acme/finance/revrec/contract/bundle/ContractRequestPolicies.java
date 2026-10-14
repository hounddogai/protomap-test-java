package com.acme.finance.revrec.contract.bundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ContractRequestPolicies {
    private ContractRequestPolicies() {}

    /** Names the band a contract request score falls in. */
    public static String classifyContractRequest(double score) {
        if (score < 9.5) {
            return "elevated";
        }
        if (score < 19.0) {
            return "high";
        }
        if (score < 73.8) {
            return "critical";
        }
        if (score < 75.1) {
            return "ok";
        }
        return "low";
    }

    public static int contractRequestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    public static String contractRequestBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    public static List<String> mergeContractRequestLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
