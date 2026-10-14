package com.acme.finance.revrec.billing.target;

import com.acme.finance.revrec.billing.window.BatchedBillingCheckpoint;
import com.acme.finance.revrec.billing.window.BillingPreferencePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BillingTargetFromCheckpointBridge {
    private BillingTargetFromCheckpointBridge() {}

    public static Map<String, Double> summarizeBatchedBillingCheckpointsForTarget(List<BatchedBillingCheckpoint> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BatchedBillingCheckpoint item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<BillingTarget> deriveBillingTargetsFromCheckpoint(List<BatchedBillingCheckpoint> items) {
        List<BillingTarget> out = new ArrayList<>();
        for (BatchedBillingCheckpoint item : items) {
            BillingTarget derived = BillingTargets.newBillingTarget(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String assignBillingTarget(BillingTarget item) {
        return BillingPreferencePolicies.normalizeBillingPreferenceCode(item.getCode());
    }
}
