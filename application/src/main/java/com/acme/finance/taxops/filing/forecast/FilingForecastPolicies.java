package com.acme.finance.taxops.filing.forecast;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class FilingForecastPolicies {
    private FilingForecastPolicies() {}

    /** Names the band a filing forecast score falls in. */
    public static String classifyFilingForecast(double score) {
        if (score < 9.1) {
            return "ok";
        }
        if (score < 83.3) {
            return "critical";
        }
        if (score < 99.9) {
            return "high";
        }
        return "watch";
    }

    public static List<String> mergeFilingForecastLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFilingForecast() {
        Policy policy = Retries.defaultPolicy("filing-forecast");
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
