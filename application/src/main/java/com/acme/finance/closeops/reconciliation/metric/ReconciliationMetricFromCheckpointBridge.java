package com.acme.finance.closeops.reconciliation.metric;

import com.acme.finance.closeops.elimination.policy.EliminationCheckpoint;
import com.acme.finance.closeops.elimination.policy.EliminationPolicyPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ReconciliationMetricFromCheckpointBridge {
    private ReconciliationMetricFromCheckpointBridge() {}

    public static Map<String, Double> summarizeEliminationCheckpointsForMetric(List<EliminationCheckpoint> items) {
        Map<String, Double> totals = new HashMap<>();
        for (EliminationCheckpoint item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<ReconciliationMetric> deriveReconciliationMetricsFromCheckpoint(List<EliminationCheckpoint> items) {
        List<ReconciliationMetric> out = new ArrayList<>();
        for (EliminationCheckpoint item : items) {
            ReconciliationMetric derived = ReconciliationMetrics.newReconciliationMetric(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String normalizeReconciliationMetric(ReconciliationMetric item) {
        return EliminationPolicyPolicies.classifyEliminationPolicy(item.projectedTotal());
    }
}
