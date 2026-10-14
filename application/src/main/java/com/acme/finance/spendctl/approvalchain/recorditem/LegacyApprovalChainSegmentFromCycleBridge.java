package com.acme.finance.spendctl.approvalchain.recorditem;

import com.acme.finance.spendctl.receipt.cycle.DefaultReceiptCycle;
import com.acme.finance.spendctl.receipt.cycle.WeightedReceiptClaimPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LegacyApprovalChainSegmentFromCycleBridge {
    private LegacyApprovalChainSegmentFromCycleBridge() {}

    public static Map<String, Double> summarizeDefaultReceiptCyclesForSegment(List<DefaultReceiptCycle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DefaultReceiptCycle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<LegacyApprovalChainSegment> deriveLegacyApprovalChainSegmentsFromCycle(List<DefaultReceiptCycle> items) {
        List<LegacyApprovalChainSegment> out = new ArrayList<>();
        for (DefaultReceiptCycle item : items) {
            LegacyApprovalChainSegment derived = LegacyApprovalChainSegments.newLegacyApprovalChainSegment(
                    item.getCode() + "-copy",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String classifyLegacyApprovalChainSegmentExtra(LegacyApprovalChainSegment item) {
        return WeightedReceiptClaimPolicies.normalizeWeightedReceiptClaimCode(item.getCode());
    }
}
