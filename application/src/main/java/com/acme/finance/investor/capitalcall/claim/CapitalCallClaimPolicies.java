package com.acme.finance.investor.capitalcall.claim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class CapitalCallClaimPolicies {
    private CapitalCallClaimPolicies() {}

    public static int capitalCallClaimSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }

    /** Names the band a capital call claim score falls in. */
    public static String classifyCapitalCallClaim(double score) {
        if (score < 12.6) {
            return "elevated";
        }
        if (score < 45.6) {
            return "ok";
        }
        if (score < 65.9) {
            return "minimal";
        }
        if (score < 96.0) {
            return "critical";
        }
        return "high";
    }

    public static List<String> mergeCapitalCallClaimLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
