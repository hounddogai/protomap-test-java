package com.acme.finance.credit.limitbreach.breachbundle;

import com.acme.finance.credit.limitbreach.bundle.FallbackLimitBreachCheckpointPolicies;
import com.acme.finance.credit.limitbreach.bundle.LimitBreachPolicy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SeasonalLimitBreachSegmentFromPolicyBridge {
    private SeasonalLimitBreachSegmentFromPolicyBridge() {}

    public static Map<String, Double> summarizeLimitBreachPoliciesForSegment(List<LimitBreachPolicy> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LimitBreachPolicy item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<SeasonalLimitBreachSegment> deriveSeasonalLimitBreachSegmentsFromPolicy(List<LimitBreachPolicy> items) {
        List<SeasonalLimitBreachSegment> out = new ArrayList<>();
        for (LimitBreachPolicy item : items) {
            SeasonalLimitBreachSegment derived = SeasonalLimitBreachSegments.newSeasonalLimitBreachSegment(
                    item.getCode() + "-next",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String classifySeasonalLimitBreachSegment(SeasonalLimitBreachSegment item) {
        return FallbackLimitBreachCheckpointPolicies.normalizeFallbackLimitBreachCheckpointCode(item.getCode());
    }
}
