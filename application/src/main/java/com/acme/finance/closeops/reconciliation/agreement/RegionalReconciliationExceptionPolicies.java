package com.acme.finance.closeops.reconciliation.agreement;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class RegionalReconciliationExceptionPolicies {
    private RegionalReconciliationExceptionPolicies() {}

    public static int regionalReconciliationExceptionSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }

    /** Names the band a regional reconciliation exception score falls in. */
    public static String classifyRegionalReconciliationException(double score) {
        if (score < 23.8) {
            return "critical";
        }
        if (score < 30.9) {
            return "watch";
        }
        return "low";
    }

    public static String regionalReconciliationExceptionBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static List<String> mergeRegionalReconciliationExceptionLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
