package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ScheduledReconciliationEstimatePolicies {
    private ScheduledReconciliationEstimatePolicies() {}

    public static List<String> mergeScheduledReconciliationEstimateLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a scheduled reconciliation estimate score falls in. */
    public static String classifyScheduledReconciliationEstimate(double score) {
        if (score < 3.7) {
            return "ok";
        }
        if (score < 24.4) {
            return "medium";
        }
        if (score < 70.7) {
            return "low";
        }
        if (score < 74.7) {
            return "critical";
        }
        return "minimal";
    }

    public static String scheduledReconciliationEstimateBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
