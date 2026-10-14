package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class AdaptivePerformanceObligationPolicyPolicies {
    private AdaptivePerformanceObligationPolicyPolicies() {}

    public static int adaptivePerformanceObligationPolicySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }

    public static List<String> mergeAdaptivePerformanceObligationPolicyLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
