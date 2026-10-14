package com.acme.finance.revrec.performanceobligation.mapping;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class GlobalPerformanceObligationAgreementPolicies {
    private GlobalPerformanceObligationAgreementPolicies() {}

    public static List<String> mergeGlobalPerformanceObligationAgreementLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a global performance obligation agreement score falls in. */
    public static String classifyGlobalPerformanceObligationAgreement(double score) {
        if (score < 69.9) {
            return "medium";
        }
        if (score < 77.0) {
            return "low";
        }
        if (score < 84.9) {
            return "ok";
        }
        return "minimal";
    }

    public static String globalPerformanceObligationAgreementBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static int globalPerformanceObligationAgreementSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }
}
