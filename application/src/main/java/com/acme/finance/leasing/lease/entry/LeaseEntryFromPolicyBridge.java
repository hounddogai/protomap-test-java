package com.acme.finance.leasing.lease.entry;

import com.acme.finance.leasing.renewal.policy.RollingRenewalMilestonePolicies;
import com.acme.finance.leasing.renewal.policy.StrictRenewalPolicy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LeaseEntryFromPolicyBridge {
    private LeaseEntryFromPolicyBridge() {}

    public static Map<String, Double> summarizeStrictRenewalPoliciesForEntry(List<StrictRenewalPolicy> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictRenewalPolicy item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<LeaseEntry> deriveLeaseEntriesFromPolicy(List<StrictRenewalPolicy> items) {
        List<LeaseEntry> out = new ArrayList<>();
        for (StrictRenewalPolicy item : items) {
            LeaseEntry derived = LeaseEntries.newLeaseEntry(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String assignLeaseEntry(LeaseEntry item) {
        return RollingRenewalMilestonePolicies.rollingRenewalMilestoneBucket(item.adjustedLoad());
    }
}
