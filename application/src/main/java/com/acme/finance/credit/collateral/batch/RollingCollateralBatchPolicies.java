package com.acme.finance.credit.collateral.batch;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class RollingCollateralBatchPolicies {
    private RollingCollateralBatchPolicies() {}

    /** Names the band a rolling collateral batch score falls in. */
    public static String classifyRollingCollateralBatch(double score) {
        if (score < 38.1) {
            return "critical";
        }
        if (score < 52.9) {
            return "ok";
        }
        if (score < 66.3) {
            return "medium";
        }
        if (score < 90.6) {
            return "low";
        }
        return "minimal";
    }

    public static double rollingCollateralBatchWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.7;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeRollingCollateralBatchLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRollingCollateralBatch() {
        Policy policy = Retries.defaultPolicy("rolling-collateral-batch");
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
