package com.acme.finance.leasing.renewal.forecast;

import com.acme.finance.leasing.remeasurement.summary.PendingRemeasurementRollup;
import com.acme.finance.leasing.remeasurement.summary.PendingRemeasurementRollupPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RenewalPolicyFromRollupBridge {
    private RenewalPolicyFromRollupBridge() {}

    public static Map<String, Double> summarizePendingRemeasurementRollupsForPolicy(List<PendingRemeasurementRollup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingRemeasurementRollup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<RenewalPolicy> deriveRenewalPoliciesFromRollup(List<PendingRemeasurementRollup> items) {
        List<RenewalPolicy> out = new ArrayList<>();
        for (PendingRemeasurementRollup item : items) {
            RenewalPolicy derived = RenewalPolicies.newRenewalPolicy(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileRenewalPolicy(RenewalPolicy item) {
        return PendingRemeasurementRollupPolicies.pendingRemeasurementRollupBucket(item.netValue());
    }
}
