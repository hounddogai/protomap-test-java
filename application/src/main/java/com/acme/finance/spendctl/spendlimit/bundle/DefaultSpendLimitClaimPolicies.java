package com.acme.finance.spendctl.spendlimit.bundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class DefaultSpendLimitClaimPolicies {
    private DefaultSpendLimitClaimPolicies() {}

    public static List<String> mergeDefaultSpendLimitClaimLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeDefaultSpendLimitClaim() {
        Policy policy = Retries.defaultPolicy("default-spend-limit-claim");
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

    /** Names the band a default spend limit claim score falls in. */
    public static String classifyDefaultSpendLimitClaim(double score) {
        if (score < 11.7) {
            return "ok";
        }
        if (score < 36.6) {
            return "medium";
        }
        return "elevated";
    }

    public static double defaultSpendLimitClaimWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.62;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
