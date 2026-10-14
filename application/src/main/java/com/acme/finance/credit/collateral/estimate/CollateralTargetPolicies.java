package com.acme.finance.credit.collateral.estimate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class CollateralTargetPolicies {
    private CollateralTargetPolicies() {}

    public static List<String> mergeCollateralTargetLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCollateralTarget() {
        Policy policy = Retries.defaultPolicy("collateral-target");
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

    /** Names the band a collateral target score falls in. */
    public static String classifyCollateralTarget(double score) {
        if (score < 82.3) {
            return "ok";
        }
        if (score < 88.0) {
            return "watch";
        }
        return "high";
    }
}
