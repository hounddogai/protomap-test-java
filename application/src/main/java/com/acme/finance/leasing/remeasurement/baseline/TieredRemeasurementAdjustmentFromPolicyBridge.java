package com.acme.finance.leasing.remeasurement.baseline;

import com.acme.finance.leasing.lease.manifest.BatchedLeasePolicy;
import com.acme.finance.leasing.lease.manifest.TieredLeaseEstimatePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TieredRemeasurementAdjustmentFromPolicyBridge {
    private TieredRemeasurementAdjustmentFromPolicyBridge() {}

    public static Map<String, Double> summarizeBatchedLeasePoliciesForAdjustment(List<BatchedLeasePolicy> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BatchedLeasePolicy item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<TieredRemeasurementAdjustment> deriveTieredRemeasurementAdjustmentsFromPolicy(List<BatchedLeasePolicy> items) {
        List<TieredRemeasurementAdjustment> out = new ArrayList<>();
        for (BatchedLeasePolicy item : items) {
            TieredRemeasurementAdjustment derived = TieredRemeasurementAdjustments.newTieredRemeasurementAdjustment(
                    item.getCode() + "-next",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String settleTieredRemeasurementAdjustment(TieredRemeasurementAdjustment item) {
        return TieredLeaseEstimatePolicies.tieredLeaseEstimateBucket(item.adjustedValue());
    }
}
