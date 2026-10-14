package com.acme.finance.spendctl.receipt.receiptagreement;

import com.acme.finance.spendctl.approvalchain.cycle.BatchedApprovalChainCyclePolicies;
import com.acme.finance.spendctl.approvalchain.cycle.SeasonalApprovalChainTarget;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ReceiptMappingFromTargetBridge {
    private ReceiptMappingFromTargetBridge() {}

    public static Map<String, Double> summarizeSeasonalApprovalChainTargetsForMapping(List<SeasonalApprovalChainTarget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SeasonalApprovalChainTarget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<ReceiptMapping> deriveReceiptMappingsFromTarget(List<SeasonalApprovalChainTarget> items) {
        List<ReceiptMapping> out = new ArrayList<>();
        for (SeasonalApprovalChainTarget item : items) {
            ReceiptMapping derived = ReceiptMappings.newReceiptMapping(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String applyReceiptMapping(ReceiptMapping item) {
        return BatchedApprovalChainCyclePolicies.batchedApprovalChainCycleBucket(item.projectedValue());
    }
}
