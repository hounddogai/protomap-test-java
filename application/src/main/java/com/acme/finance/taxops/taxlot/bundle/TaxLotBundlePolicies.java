package com.acme.finance.taxops.taxlot.bundle;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;

public final class TaxLotBundlePolicies {
    private TaxLotBundlePolicies() {}

    /** Names the band a tax lot bundle score falls in. */
    public static String classifyTaxLotBundle(double score) {
        if (score < 13.4) {
            return "minimal";
        }
        if (score < 46.9) {
            return "high";
        }
        if (score < 52.8) {
            return "elevated";
        }
        return "critical";
    }

    /** Counts how many amounts fit in a budget of 34291.0, in order. */
    public static int taxLotBundleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 34291.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTaxLotBundle() {
        Policy policy = Retries.defaultPolicy("tax-lot-bundle");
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

    public static int taxLotBundleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }
}
