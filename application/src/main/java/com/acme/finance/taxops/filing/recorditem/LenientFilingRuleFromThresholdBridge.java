package com.acme.finance.taxops.filing.recorditem;

import com.acme.finance.taxops.nexus.threshold.NexusReviewPolicies;
import com.acme.finance.taxops.nexus.threshold.NexusThreshold;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LenientFilingRuleFromThresholdBridge {
    private LenientFilingRuleFromThresholdBridge() {}

    public static Map<String, Double> summarizeNexusThresholdsForRule(List<NexusThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (NexusThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<LenientFilingRule> deriveLenientFilingRulesFromThreshold(List<NexusThreshold> items) {
        List<LenientFilingRule> out = new ArrayList<>();
        for (NexusThreshold item : items) {
            LenientFilingRule derived = LenientFilingRules.newLenientFilingRule(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String resolveLenientFilingRule(LenientFilingRule item) {
        return NexusReviewPolicies.classifyNexusReview(item.effectiveValue());
    }
}
