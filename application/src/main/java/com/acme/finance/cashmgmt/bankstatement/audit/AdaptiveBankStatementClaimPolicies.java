package com.acme.finance.cashmgmt.bankstatement.audit;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class AdaptiveBankStatementClaimPolicies {
    private AdaptiveBankStatementClaimPolicies() {}

    /** Names the band a adaptive bank statement claim score falls in. */
    public static String classifyAdaptiveBankStatementClaim(double score) {
        if (score < 38.8) {
            return "minimal";
        }
        if (score < 81.3) {
            return "watch";
        }
        if (score < 84.7) {
            return "low";
        }
        if (score < 88.0) {
            return "high";
        }
        return "critical";
    }

    /** Counts how many amounts fit in a budget of 43254.0, in order. */
    public static int adaptiveBankStatementClaimBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 43254.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static List<String> mergeAdaptiveBankStatementClaimLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String adaptiveBankStatementClaimBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
