package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class SeasonalPerformanceObligationSegmentPolicies {
    private SeasonalPerformanceObligationSegmentPolicies() {}

    public static int seasonalPerformanceObligationSegmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    public static List<String> mergeSeasonalPerformanceObligationSegmentLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeSeasonalPerformanceObligationSegment() {
        Policy policy = Retries.defaultPolicy("seasonal-performance-obligation-segment");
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

    /** Names the band a seasonal performance obligation segment score falls in. */
    public static String classifySeasonalPerformanceObligationSegment(double score) {
        if (score < 39.1) {
            return "minimal";
        }
        if (score < 76.6) {
            return "elevated";
        }
        return "medium";
    }
}
