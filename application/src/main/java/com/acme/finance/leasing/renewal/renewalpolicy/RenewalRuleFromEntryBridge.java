package com.acme.finance.leasing.renewal.renewalpolicy;

import com.acme.finance.leasing.lease.entry.LeaseEntry;
import com.acme.finance.leasing.lease.entry.WeightedLeaseCheckpointPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RenewalRuleFromEntryBridge {
    private RenewalRuleFromEntryBridge() {}

    public static Map<String, Double> summarizeLeaseEntriesForRule(List<LeaseEntry> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LeaseEntry item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<RenewalRule> deriveRenewalRulesFromEntry(List<LeaseEntry> items) {
        List<RenewalRule> out = new ArrayList<>();
        for (LeaseEntry item : items) {
            RenewalRule derived = RenewalRules.newRenewalRule(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String scoreRenewalRule(RenewalRule item) {
        return WeightedLeaseCheckpointPolicies.weightedLeaseCheckpointBucket(item.measuredValue());
    }
}
