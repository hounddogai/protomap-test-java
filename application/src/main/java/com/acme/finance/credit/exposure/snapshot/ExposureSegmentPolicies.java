package com.acme.finance.credit.exposure.snapshot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ExposureSegmentPolicies {
    private ExposureSegmentPolicies() {}

    public static int exposureSegmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }

    public static List<String> mergeExposureSegmentLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a exposure segment score falls in. */
    public static String classifyExposureSegment(double score) {
        if (score < 48.8) {
            return "elevated";
        }
        if (score < 51.5) {
            return "high";
        }
        if (score < 88.4) {
            return "minimal";
        }
        if (score < 94.8) {
            return "low";
        }
        return "medium";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeExposureSegment() {
        Policy policy = Retries.defaultPolicy("exposure-segment");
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
