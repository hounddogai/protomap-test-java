package com.acme.finance.taxops.taxreturn.audit;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class DefaultTaxReturnBaselinePolicies {
    private DefaultTaxReturnBaselinePolicies() {}

    public static double defaultTaxReturnBaselineWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.79;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeDefaultTaxReturnBaselineLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeDefaultTaxReturnBaseline() {
        Policy policy = Retries.defaultPolicy("default-tax-return-baseline");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 1);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Names the band a default tax return baseline score falls in. */
    public static String classifyDefaultTaxReturnBaseline(double score) {
        if (score < 3.7) {
            return "low";
        }
        if (score < 20.6) {
            return "elevated";
        }
        return "ok";
    }
}
