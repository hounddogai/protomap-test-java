package com.acme.finance.credit.limitbreach.estimate;

import com.acme.finance.credit.limitbreach.digest.LegacyLimitBreachSlotPolicies;
import com.acme.finance.credit.limitbreach.digest.PrimaryLimitBreachSegment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StrictLimitBreachEstimateFromSegmentBridge {
    private StrictLimitBreachEstimateFromSegmentBridge() {}

    public static Map<String, Double> summarizePrimaryLimitBreachSegmentsForEstimate(List<PrimaryLimitBreachSegment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PrimaryLimitBreachSegment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<StrictLimitBreachEstimate> deriveStrictLimitBreachEstimatesFromSegment(List<PrimaryLimitBreachSegment> items) {
        List<StrictLimitBreachEstimate> out = new ArrayList<>();
        for (PrimaryLimitBreachSegment item : items) {
            StrictLimitBreachEstimate derived = StrictLimitBreachEstimates.newStrictLimitBreachEstimate(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String computeStrictLimitBreachEstimate(StrictLimitBreachEstimate item) {
        return LegacyLimitBreachSlotPolicies.legacyLimitBreachSlotBucket(item.netValue());
    }
}
