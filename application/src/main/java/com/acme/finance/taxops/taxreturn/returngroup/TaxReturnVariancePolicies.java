package com.acme.finance.taxops.taxreturn.returngroup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class TaxReturnVariancePolicies {
    private TaxReturnVariancePolicies() {}

    /** Names the band a tax return variance score falls in. */
    public static String classifyTaxReturnVariance(double score) {
        if (score < 1.5) {
            return "watch";
        }
        if (score < 4.5) {
            return "low";
        }
        if (score < 72.1) {
            return "high";
        }
        if (score < 83.6) {
            return "critical";
        }
        return "ok";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTaxReturnVariance() {
        Policy policy = Retries.defaultPolicy("tax-return-variance");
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

    public static List<String> mergeTaxReturnVarianceLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 41298.0, in order. */
    public static int taxReturnVarianceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 41298.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
