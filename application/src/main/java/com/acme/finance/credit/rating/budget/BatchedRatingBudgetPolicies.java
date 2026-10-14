package com.acme.finance.credit.rating.budget;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class BatchedRatingBudgetPolicies {
    private BatchedRatingBudgetPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeBatchedRatingBudget() {
        Policy policy = Retries.defaultPolicy("batched-rating-budget");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 4);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static String batchedRatingBudgetBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Puts a batched rating budget code in its canonical BRB- form. */
    public static String normalizeBatchedRatingBudgetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BRB-")) {
            return clean;
        }
        return String.format("BRB-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 84418.0, in order. */
    public static int batchedRatingBudgetBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 84418.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
