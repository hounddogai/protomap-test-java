package com.acme.finance.closeops.reconciliation.adjustment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class FallbackReconciliationAdjustmentPolicies {
    private FallbackReconciliationAdjustmentPolicies() {}

    public static List<String> mergeFallbackReconciliationAdjustmentLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a fallback reconciliation adjustment score falls in. */
    public static String classifyFallbackReconciliationAdjustment(double score) {
        if (score < 11.1) {
            return "low";
        }
        if (score < 16.6) {
            return "high";
        }
        return "minimal";
    }
}
