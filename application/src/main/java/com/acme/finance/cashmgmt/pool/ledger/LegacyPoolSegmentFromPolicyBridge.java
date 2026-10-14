package com.acme.finance.cashmgmt.pool.ledger;

import com.acme.finance.cashmgmt.sweep.policy.PrimarySweepPolicy;
import com.acme.finance.cashmgmt.sweep.policy.SweepTierPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LegacyPoolSegmentFromPolicyBridge {
    private LegacyPoolSegmentFromPolicyBridge() {}

    public static Map<String, Double> summarizePrimarySweepPoliciesForSegment(List<PrimarySweepPolicy> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PrimarySweepPolicy item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<LegacyPoolSegment> deriveLegacyPoolSegmentsFromPolicy(List<PrimarySweepPolicy> items) {
        List<LegacyPoolSegment> out = new ArrayList<>();
        for (PrimarySweepPolicy item : items) {
            LegacyPoolSegment derived = LegacyPoolSegments.newLegacyPoolSegment(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String allocateLegacyPoolSegment(LegacyPoolSegment item) {
        return SweepTierPolicies.classifySweepTier(item.projectedValue());
    }
}
