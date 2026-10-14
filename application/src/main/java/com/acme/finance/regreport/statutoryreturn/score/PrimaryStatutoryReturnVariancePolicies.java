package com.acme.finance.regreport.statutoryreturn.score;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PrimaryStatutoryReturnVariancePolicies {
    private PrimaryStatutoryReturnVariancePolicies() {}

    /** Names the band a primary statutory return variance score falls in. */
    public static String classifyPrimaryStatutoryReturnVariance(double score) {
        if (score < 5.3) {
            return "elevated";
        }
        if (score < 54.1) {
            return "low";
        }
        if (score < 60.3) {
            return "watch";
        }
        if (score < 64.1) {
            return "ok";
        }
        return "medium";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePrimaryStatutoryReturnVariance() {
        Policy policy = Retries.defaultPolicy("primary-statutory-return-variance");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 3);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static List<String> mergePrimaryStatutoryReturnVarianceLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 89210.0, in order. */
    public static int primaryStatutoryReturnVarianceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 89210.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
