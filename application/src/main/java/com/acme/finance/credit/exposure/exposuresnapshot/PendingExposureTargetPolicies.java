package com.acme.finance.credit.exposure.exposuresnapshot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PendingExposureTargetPolicies {
    private PendingExposureTargetPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePendingExposureTarget() {
        Policy policy = Retries.defaultPolicy("pending-exposure-target");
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

    /** Names the band a pending exposure target score falls in. */
    public static String classifyPendingExposureTarget(double score) {
        if (score < 7.5) {
            return "low";
        }
        if (score < 34.6) {
            return "watch";
        }
        if (score < 94.3) {
            return "elevated";
        }
        if (score < 99.2) {
            return "high";
        }
        return "minimal";
    }

    public static List<String> mergePendingExposureTargetLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
