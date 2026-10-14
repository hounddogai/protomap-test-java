package com.acme.finance.investor.distribution.policy;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class DistributionPolicyPolicies {
    private DistributionPolicyPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeDistributionPolicy() {
        Policy policy = Retries.defaultPolicy("distribution-policy");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 2);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static List<String> mergeDistributionPolicyLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String distributionPolicyBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Names the band a distribution policy score falls in. */
    public static String classifyDistributionPolicy(double score) {
        if (score < 62.3) {
            return "elevated";
        }
        if (score < 75.5) {
            return "watch";
        }
        return "ok";
    }
}
