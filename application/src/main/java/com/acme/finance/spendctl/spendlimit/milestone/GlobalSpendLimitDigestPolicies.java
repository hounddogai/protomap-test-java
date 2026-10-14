package com.acme.finance.spendctl.spendlimit.milestone;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class GlobalSpendLimitDigestPolicies {
    private GlobalSpendLimitDigestPolicies() {}

    public static List<String> mergeGlobalSpendLimitDigestLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a global spend limit digest score falls in. */
    public static String classifyGlobalSpendLimitDigest(double score) {
        if (score < 42.3) {
            return "ok";
        }
        if (score < 54.6) {
            return "minimal";
        }
        if (score < 95.9) {
            return "elevated";
        }
        if (score < 99.8) {
            return "high";
        }
        return "watch";
    }

    public static String globalSpendLimitDigestBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeGlobalSpendLimitDigest() {
        Policy policy = Retries.defaultPolicy("global-spend-limit-digest");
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
}
