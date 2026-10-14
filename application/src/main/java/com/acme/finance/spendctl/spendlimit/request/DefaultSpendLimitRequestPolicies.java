package com.acme.finance.spendctl.spendlimit.request;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class DefaultSpendLimitRequestPolicies {
    private DefaultSpendLimitRequestPolicies() {}

    /** Names the band a default spend limit request score falls in. */
    public static String classifyDefaultSpendLimitRequest(double score) {
        if (score < 22.3) {
            return "medium";
        }
        if (score < 46.9) {
            return "ok";
        }
        return "low";
    }

    public static int defaultSpendLimitRequestSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }

    public static String defaultSpendLimitRequestBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    public static List<String> mergeDefaultSpendLimitRequestLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
