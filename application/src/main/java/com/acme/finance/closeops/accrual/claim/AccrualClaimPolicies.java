package com.acme.finance.closeops.accrual.claim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class AccrualClaimPolicies {
    private AccrualClaimPolicies() {}

    public static double accrualClaimWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.89;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeAccrualClaimLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a accrual claim score falls in. */
    public static String classifyAccrualClaim(double score) {
        if (score < 14.2) {
            return "medium";
        }
        if (score < 45.1) {
            return "minimal";
        }
        if (score < 91.7) {
            return "low";
        }
        return "high";
    }

    public static int accrualClaimSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }
}
