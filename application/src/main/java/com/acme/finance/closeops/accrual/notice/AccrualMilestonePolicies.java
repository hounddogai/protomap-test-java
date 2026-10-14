package com.acme.finance.closeops.accrual.notice;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class AccrualMilestonePolicies {
    private AccrualMilestonePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAccrualMilestone() {
        Policy policy = Retries.defaultPolicy("accrual-milestone");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 3);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static List<String> mergeAccrualMilestoneLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a accrual milestone score falls in. */
    public static String classifyAccrualMilestone(double score) {
        if (score < 16.2) {
            return "watch";
        }
        if (score < 16.9) {
            return "ok";
        }
        if (score < 25.7) {
            return "medium";
        }
        if (score < 31.8) {
            return "critical";
        }
        return "minimal";
    }
}
