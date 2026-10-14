package com.acme.finance.spendctl.spendlimit.claim;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class SpendLimitClaimPolicies {
    private SpendLimitClaimPolicies() {}

    public static List<String> mergeSpendLimitClaimLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a spend limit claim score falls in. */
    public static String classifySpendLimitClaim(double score) {
        if (score < 8.5) {
            return "watch";
        }
        if (score < 33.6) {
            return "low";
        }
        return "minimal";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeSpendLimitClaim() {
        Policy policy = Retries.defaultPolicy("spend-limit-claim");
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

    public static int spendLimitClaimSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }
}
