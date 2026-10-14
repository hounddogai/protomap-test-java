package com.acme.finance.closeops.periodclose.mapping;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PeriodCloseGroupPolicies {
    private PeriodCloseGroupPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePeriodCloseGroup() {
        Policy policy = Retries.defaultPolicy("period-close-group");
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

    /** Names the band a period close group score falls in. */
    public static String classifyPeriodCloseGroup(double score) {
        if (score < 15.4) {
            return "minimal";
        }
        if (score < 68.4) {
            return "critical";
        }
        if (score < 95.0) {
            return "high";
        }
        return "low";
    }

    public static List<String> mergePeriodCloseGroupLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
