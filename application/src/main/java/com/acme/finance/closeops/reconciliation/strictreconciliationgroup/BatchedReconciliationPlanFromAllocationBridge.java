package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import com.acme.finance.closeops.consolidation.request.ConsolidationRequestPolicies;
import com.acme.finance.closeops.consolidation.request.LenientConsolidationAllocation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BatchedReconciliationPlanFromAllocationBridge {
    private BatchedReconciliationPlanFromAllocationBridge() {}

    public static Map<String, Double> summarizeLenientConsolidationAllocationsForPlan(List<LenientConsolidationAllocation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LenientConsolidationAllocation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<BatchedReconciliationPlan> deriveBatchedReconciliationPlansFromAllocation(List<LenientConsolidationAllocation> items) {
        List<BatchedReconciliationPlan> out = new ArrayList<>();
        for (LenientConsolidationAllocation item : items) {
            BatchedReconciliationPlan derived = BatchedReconciliationPlans.newBatchedReconciliationPlan(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String normalizeBatchedReconciliationPlan(BatchedReconciliationPlan item) {
        return ConsolidationRequestPolicies.consolidationRequestBucket(item.measuredValue());
    }
}
