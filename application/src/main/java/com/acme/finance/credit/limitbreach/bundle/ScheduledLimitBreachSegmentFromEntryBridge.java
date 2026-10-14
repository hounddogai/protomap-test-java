package com.acme.finance.credit.limitbreach.bundle;

import com.acme.finance.credit.limitbreach.metric.LimitBreachAuditPolicies;
import com.acme.finance.credit.limitbreach.metric.LimitBreachEntry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduledLimitBreachSegmentFromEntryBridge {
    private ScheduledLimitBreachSegmentFromEntryBridge() {}

    public static Map<String, Double> summarizeLimitBreachEntriesForSegment(List<LimitBreachEntry> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LimitBreachEntry item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduledLimitBreachSegment> deriveScheduledLimitBreachSegmentsFromEntry(List<LimitBreachEntry> items) {
        List<ScheduledLimitBreachSegment> out = new ArrayList<>();
        for (LimitBreachEntry item : items) {
            ScheduledLimitBreachSegment derived = ScheduledLimitBreachSegments.newScheduledLimitBreachSegment(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double planScheduledLimitBreachSegment(ScheduledLimitBreachSegment item) {
        return LimitBreachAuditPolicies.limitBreachAuditWeight(8, true);
    }
}
