package com.acme.finance.taxops.provision.preference;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class RollingProvisionSummaryPolicies {
    private RollingProvisionSummaryPolicies() {}

    public static List<String> mergeRollingProvisionSummaryLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRollingProvisionSummary() {
        Policy policy = Retries.defaultPolicy("rolling-provision-summary");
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

    /** Names the band a rolling provision summary score falls in. */
    public static String classifyRollingProvisionSummary(double score) {
        if (score < 66.3) {
            return "medium";
        }
        if (score < 81.6) {
            return "low";
        }
        return "ok";
    }
}
