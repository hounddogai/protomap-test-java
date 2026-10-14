package com.acme.finance.cashmgmt.pool.template;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PoolAgreementPolicies {
    private PoolAgreementPolicies() {}

    public static List<String> mergePoolAgreementLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String poolAgreementBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Names the band a pool agreement score falls in. */
    public static String classifyPoolAgreement(double score) {
        if (score < 20.5) {
            return "low";
        }
        if (score < 75.8) {
            return "minimal";
        }
        if (score < 78.3) {
            return "high";
        }
        return "critical";
    }

    public static int poolAgreementSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }
}
