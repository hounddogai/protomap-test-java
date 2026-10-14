package com.acme.finance.credit.collateral.estimate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ScheduledCollateralScorePolicies {
    private ScheduledCollateralScorePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeScheduledCollateralScore() {
        Policy policy = Retries.defaultPolicy("scheduled-collateral-score");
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

    public static int scheduledCollateralScoreSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    public static List<String> mergeScheduledCollateralScoreLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a scheduled collateral score score falls in. */
    public static String classifyScheduledCollateralScore(double score) {
        if (score < 8.2) {
            return "elevated";
        }
        if (score < 42.9) {
            return "critical";
        }
        if (score < 61.8) {
            return "minimal";
        }
        return "watch";
    }
}
