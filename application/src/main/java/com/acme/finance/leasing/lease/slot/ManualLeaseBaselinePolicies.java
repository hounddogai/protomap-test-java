package com.acme.finance.leasing.lease.slot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ManualLeaseBaselinePolicies {
    private ManualLeaseBaselinePolicies() {}

    /** Names the band a manual lease baseline score falls in. */
    public static String classifyManualLeaseBaseline(double score) {
        if (score < 34.5) {
            return "elevated";
        }
        if (score < 69.2) {
            return "watch";
        }
        if (score < 81.6) {
            return "critical";
        }
        if (score < 85.2) {
            return "ok";
        }
        return "medium";
    }

    public static List<String> mergeManualLeaseBaselineLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeManualLeaseBaseline() {
        Policy policy = Retries.defaultPolicy("manual-lease-baseline");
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

    public static int manualLeaseBaselineSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }
}
