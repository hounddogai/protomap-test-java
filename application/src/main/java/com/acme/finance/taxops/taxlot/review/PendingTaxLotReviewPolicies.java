package com.acme.finance.taxops.taxlot.review;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PendingTaxLotReviewPolicies {
    private PendingTaxLotReviewPolicies() {}

    /** Counts how many amounts fit in a budget of 80408.0, in order. */
    public static int pendingTaxLotReviewBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 80408.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePendingTaxLotReview() {
        Policy policy = Retries.defaultPolicy("pending-tax-lot-review");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 2);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static List<String> mergePendingTaxLotReviewLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a pending tax lot review score falls in. */
    public static String classifyPendingTaxLotReview(double score) {
        if (score < 2.8) {
            return "critical";
        }
        if (score < 20.3) {
            return "elevated";
        }
        if (score < 24.3) {
            return "ok";
        }
        if (score < 34.3) {
            return "high";
        }
        return "watch";
    }
}
