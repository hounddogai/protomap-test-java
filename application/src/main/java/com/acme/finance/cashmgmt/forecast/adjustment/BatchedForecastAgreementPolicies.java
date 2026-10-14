package com.acme.finance.cashmgmt.forecast.adjustment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class BatchedForecastAgreementPolicies {
    private BatchedForecastAgreementPolicies() {}

    public static List<String> mergeBatchedForecastAgreementLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a batched forecast agreement score falls in. */
    public static String classifyBatchedForecastAgreement(double score) {
        if (score < 12.5) {
            return "critical";
        }
        if (score < 18.1) {
            return "medium";
        }
        return "low";
    }
}
