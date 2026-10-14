package com.acme.finance.spendctl.approvalchain.estimate;

import com.acme.finance.spendctl.approvalchain.cycle.BatchedApprovalChainCycle;
import com.acme.finance.spendctl.approvalchain.cycle.BatchedApprovalChainCyclePolicies;
import com.acme.finance.spendctl.vendorspend.review.VendorSpendCycle;
import com.acme.finance.spendctl.vendorspend.review.VendorSpendReviewPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TieredApprovalChainEstimateFromCycleBridge {
    private TieredApprovalChainEstimateFromCycleBridge() {}

    public static Map<String, Double> summarizeBatchedApprovalChainCyclesForEstimate(List<BatchedApprovalChainCycle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BatchedApprovalChainCycle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<TieredApprovalChainEstimate> deriveTieredApprovalChainEstimatesFromCycle(List<BatchedApprovalChainCycle> items) {
        List<TieredApprovalChainEstimate> out = new ArrayList<>();
        for (BatchedApprovalChainCycle item : items) {
            TieredApprovalChainEstimate derived = TieredApprovalChainEstimates.newTieredApprovalChainEstimate(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String matchTieredApprovalChainEstimate(TieredApprovalChainEstimate item) {
        return BatchedApprovalChainCyclePolicies.classifyBatchedApprovalChainCycle(item.effectiveTotal());
    }

    public static Map<String, Double> summarizeVendorSpendCyclesForEstimate(List<VendorSpendCycle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (VendorSpendCycle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<TieredApprovalChainEstimate> deriveTieredApprovalChainEstimatesFromCycleExtra(List<VendorSpendCycle> items) {
        List<TieredApprovalChainEstimate> out = new ArrayList<>();
        for (VendorSpendCycle item : items) {
            TieredApprovalChainEstimate derived = TieredApprovalChainEstimates.newTieredApprovalChainEstimate(
                    item.getCode() + "-draft",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String classifyTieredApprovalChainEstimateExtra(TieredApprovalChainEstimate item) {
        return VendorSpendReviewPolicies.normalizeVendorSpendReviewCode(item.getCode());
    }
}
