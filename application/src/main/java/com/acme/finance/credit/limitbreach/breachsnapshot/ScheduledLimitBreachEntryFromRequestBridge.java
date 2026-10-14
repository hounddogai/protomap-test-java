package com.acme.finance.credit.limitbreach.breachsnapshot;

import com.acme.finance.credit.limitbreach.request.LimitBreachRequest;
import com.acme.finance.credit.limitbreach.request.LimitBreachRulePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduledLimitBreachEntryFromRequestBridge {
    private ScheduledLimitBreachEntryFromRequestBridge() {}

    public static Map<String, Double> summarizeLimitBreachRequestsForEntry(List<LimitBreachRequest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LimitBreachRequest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduledLimitBreachEntry> deriveScheduledLimitBreachEntriesFromRequest(List<LimitBreachRequest> items) {
        List<ScheduledLimitBreachEntry> out = new ArrayList<>();
        for (LimitBreachRequest item : items) {
            ScheduledLimitBreachEntry derived = ScheduledLimitBreachEntries.newScheduledLimitBreachEntry(
                    item.getCode() + "-copy",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double resolveScheduledLimitBreachEntry(ScheduledLimitBreachEntry item) {
        return LimitBreachRulePolicies.limitBreachRuleWeight(6, true);
    }
}
