package com.acme.finance.credit.rating.rule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class GlobalRatingForecastPolicies {
    private GlobalRatingForecastPolicies() {}

    public static List<String> mergeGlobalRatingForecastLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeGlobalRatingForecast() {
        Policy policy = Retries.defaultPolicy("global-rating-forecast");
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

    public static String globalRatingForecastBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Names the band a global rating forecast score falls in. */
    public static String classifyGlobalRatingForecast(double score) {
        if (score < 15.5) {
            return "low";
        }
        if (score < 23.4) {
            return "medium";
        }
        if (score < 84.2) {
            return "high";
        }
        if (score < 96.3) {
            return "ok";
        }
        return "elevated";
    }
}
