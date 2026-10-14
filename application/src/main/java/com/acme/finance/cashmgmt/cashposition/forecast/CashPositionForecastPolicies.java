package com.acme.finance.cashmgmt.cashposition.forecast;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class CashPositionForecastPolicies {
    private CashPositionForecastPolicies() {}

    /** Names the band a cash position forecast score falls in. */
    public static String classifyCashPositionForecast(double score) {
        if (score < 5.1) {
            return "low";
        }
        if (score < 56.7) {
            return "elevated";
        }
        if (score < 97.0) {
            return "critical";
        }
        return "medium";
    }

    public static List<String> mergeCashPositionForecastLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCashPositionForecast() {
        Policy policy = Retries.defaultPolicy("cash-position-forecast");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 5);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
