package com.acme.finance.revrec.deferral.summary;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class DeferralSummaryPolicies {
    private DeferralSummaryPolicies() {}

    public static List<String> mergeDeferralSummaryLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a deferral summary score falls in. */
    public static String classifyDeferralSummary(double score) {
        if (score < 65.8) {
            return "low";
        }
        if (score < 69.5) {
            return "medium";
        }
        if (score < 98.5) {
            return "elevated";
        }
        return "watch";
    }

    public static String deferralSummaryBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    public static int deferralSummarySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }
}
