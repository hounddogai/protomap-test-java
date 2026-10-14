package com.acme.finance.spendctl.policybreach.review;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class StrictPolicyBreachClaimPolicies {
    private StrictPolicyBreachClaimPolicies() {}

    public static String strictPolicyBreachClaimBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    public static int strictPolicyBreachClaimSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }

    public static List<String> mergeStrictPolicyBreachClaimLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a strict policy breach claim score falls in. */
    public static String classifyStrictPolicyBreachClaim(double score) {
        if (score < 22.3) {
            return "ok";
        }
        if (score < 33.9) {
            return "elevated";
        }
        return "medium";
    }
}
