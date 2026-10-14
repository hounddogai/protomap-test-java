package com.acme.finance.fpna.driver.driverrule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class FallbackDriverBaselinePolicies {
    private FallbackDriverBaselinePolicies() {}

    /** Names the band a fallback driver baseline score falls in. */
    public static String classifyFallbackDriverBaseline(double score) {
        if (score < 58.2) {
            return "ok";
        }
        if (score < 83.9) {
            return "elevated";
        }
        return "medium";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFallbackDriverBaseline() {
        Policy policy = Retries.defaultPolicy("fallback-driver-baseline");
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

    /** Counts how many amounts fit in a budget of 11165.0, in order. */
    public static int fallbackDriverBaselineBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 11165.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static List<String> mergeFallbackDriverBaselineLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
