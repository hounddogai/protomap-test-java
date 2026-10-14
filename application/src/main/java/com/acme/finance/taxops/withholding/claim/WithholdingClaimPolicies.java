package com.acme.finance.taxops.withholding.claim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class WithholdingClaimPolicies {
    private WithholdingClaimPolicies() {}

    public static List<String> mergeWithholdingClaimLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a withholding claim score falls in. */
    public static String classifyWithholdingClaim(double score) {
        if (score < 3.6) {
            return "elevated";
        }
        if (score < 24.3) {
            return "low";
        }
        if (score < 60.8) {
            return "minimal";
        }
        if (score < 82.9) {
            return "watch";
        }
        return "critical";
    }

    /** Counts how many amounts fit in a budget of 13185.0, in order. */
    public static int withholdingClaimBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 13185.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
