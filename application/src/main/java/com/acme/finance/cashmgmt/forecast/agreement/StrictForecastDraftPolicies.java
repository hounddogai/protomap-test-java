package com.acme.finance.cashmgmt.forecast.agreement;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class StrictForecastDraftPolicies {
    private StrictForecastDraftPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeStrictForecastDraft() {
        Policy policy = Retries.defaultPolicy("strict-forecast-draft");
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

    public static List<String> mergeStrictForecastDraftLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a strict forecast draft score falls in. */
    public static String classifyStrictForecastDraft(double score) {
        if (score < 7.8) {
            return "elevated";
        }
        if (score < 31.8) {
            return "critical";
        }
        if (score < 40.0) {
            return "low";
        }
        if (score < 41.7) {
            return "ok";
        }
        return "minimal";
    }
}
