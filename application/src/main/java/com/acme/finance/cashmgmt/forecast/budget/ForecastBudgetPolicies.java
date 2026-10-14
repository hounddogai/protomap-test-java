package com.acme.finance.cashmgmt.forecast.budget;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ForecastBudgetPolicies {
    private ForecastBudgetPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeForecastBudget() {
        Policy policy = Retries.defaultPolicy("forecast-budget");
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

    public static int forecastBudgetSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }

    public static List<String> mergeForecastBudgetLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a forecast budget score falls in. */
    public static String classifyForecastBudget(double score) {
        if (score < 16.9) {
            return "critical";
        }
        if (score < 52.9) {
            return "elevated";
        }
        return "minimal";
    }
}
