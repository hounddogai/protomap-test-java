package com.acme.finance.investor.commitment.audit;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class CommitmentClaimPolicies {
    private CommitmentClaimPolicies() {}

    /** Counts how many amounts fit in a budget of 85002.0, in order. */
    public static int commitmentClaimBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 85002.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a commitment claim score falls in. */
    public static String classifyCommitmentClaim(double score) {
        if (score < 29.4) {
            return "elevated";
        }
        if (score < 43.5) {
            return "minimal";
        }
        if (score < 63.4) {
            return "watch";
        }
        return "ok";
    }

    public static List<String> mergeCommitmentClaimLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
