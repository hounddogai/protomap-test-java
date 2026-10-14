package com.acme.finance.credit.collateral.collateralthreshold;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class BatchedCollateralBaselinePolicies {
    private BatchedCollateralBaselinePolicies() {}

    /** Names the band a batched collateral baseline score falls in. */
    public static String classifyBatchedCollateralBaseline(double score) {
        if (score < 28.6) {
            return "low";
        }
        if (score < 31.6) {
            return "high";
        }
        if (score < 51.4) {
            return "ok";
        }
        if (score < 59.6) {
            return "elevated";
        }
        return "watch";
    }

    public static List<String> mergeBatchedCollateralBaselineLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeBatchedCollateralBaseline() {
        Policy policy = Retries.defaultPolicy("batched-collateral-baseline");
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
