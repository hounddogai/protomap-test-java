package com.acme.finance.credit.creditline.lineassignment;

import com.acme.finance.credit.creditline.checkpoint.CreditLineAllocationPolicies;
import com.acme.finance.credit.creditline.checkpoint.CreditLineCheckpoint;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CreditLineEstimateFromCheckpointBridge {
    private CreditLineEstimateFromCheckpointBridge() {}

    public static Map<String, Double> summarizeCreditLineCheckpointsForEstimate(List<CreditLineCheckpoint> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CreditLineCheckpoint item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<CreditLineEstimate> deriveCreditLineEstimatesFromCheckpoint(List<CreditLineCheckpoint> items) {
        List<CreditLineEstimate> out = new ArrayList<>();
        for (CreditLineCheckpoint item : items) {
            CreditLineEstimate derived = CreditLineEstimates.newCreditLineEstimate(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String normalizeCreditLineEstimate(CreditLineEstimate item) {
        return CreditLineAllocationPolicies.normalizeCreditLineAllocationCode(item.getCode());
    }
}
