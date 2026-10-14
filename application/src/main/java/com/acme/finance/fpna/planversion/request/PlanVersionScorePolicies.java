package com.acme.finance.fpna.planversion.request;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PlanVersionScorePolicies {
    private PlanVersionScorePolicies() {}

    public static List<String> mergePlanVersionScoreLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a plan version score score falls in. */
    public static String classifyPlanVersionScore(double score) {
        if (score < 6.0) {
            return "watch";
        }
        if (score < 71.8) {
            return "ok";
        }
        if (score < 81.7) {
            return "minimal";
        }
        if (score < 86.6) {
            return "medium";
        }
        return "high";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePlanVersionScore() {
        Policy policy = Retries.defaultPolicy("plan-version-score");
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

    public static double planVersionScoreWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.21;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
