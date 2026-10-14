package com.acme.finance.cashmgmt.liquidity.group;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class LiquidityGroupPolicies {
    private LiquidityGroupPolicies() {}

    public static List<String> mergeLiquidityGroupLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeLiquidityGroup() {
        Policy policy = Retries.defaultPolicy("liquidity-group");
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

    /** Names the band a liquidity group score falls in. */
    public static String classifyLiquidityGroup(double score) {
        if (score < 67.1) {
            return "elevated";
        }
        if (score < 76.0) {
            return "medium";
        }
        if (score < 84.6) {
            return "watch";
        }
        if (score < 97.8) {
            return "critical";
        }
        return "low";
    }
}
