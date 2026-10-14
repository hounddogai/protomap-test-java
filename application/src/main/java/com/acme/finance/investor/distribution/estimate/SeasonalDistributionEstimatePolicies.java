package com.acme.finance.investor.distribution.estimate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class SeasonalDistributionEstimatePolicies {
    private SeasonalDistributionEstimatePolicies() {}

    public static int seasonalDistributionEstimateSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }

    public static List<String> mergeSeasonalDistributionEstimateLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeSeasonalDistributionEstimate() {
        Policy policy = Retries.defaultPolicy("seasonal-distribution-estimate");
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

    /** Names the band a seasonal distribution estimate score falls in. */
    public static String classifySeasonalDistributionEstimate(double score) {
        if (score < 8.4) {
            return "low";
        }
        if (score < 11.4) {
            return "ok";
        }
        if (score < 81.7) {
            return "elevated";
        }
        return "critical";
    }
}
