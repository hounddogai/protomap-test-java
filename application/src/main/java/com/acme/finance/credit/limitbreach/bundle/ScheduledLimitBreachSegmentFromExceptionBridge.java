package com.acme.finance.credit.limitbreach.bundle;

import com.acme.finance.credit.covenant.covenantclaim.CovenantException;
import com.acme.finance.credit.covenant.covenantclaim.WeightedCovenantClaimPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduledLimitBreachSegmentFromExceptionBridge {
    private ScheduledLimitBreachSegmentFromExceptionBridge() {}

    public static Map<String, Double> summarizeCovenantExceptionsForSegment(List<CovenantException> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CovenantException item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduledLimitBreachSegment> deriveScheduledLimitBreachSegmentsFromException(List<CovenantException> items) {
        List<ScheduledLimitBreachSegment> out = new ArrayList<>();
        for (CovenantException item : items) {
            ScheduledLimitBreachSegment derived = ScheduledLimitBreachSegments.newScheduledLimitBreachSegment(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String normalizeScheduledLimitBreachSegment(ScheduledLimitBreachSegment item) {
        return WeightedCovenantClaimPolicies.weightedCovenantClaimBucket(item.projectedTotal());
    }
}
