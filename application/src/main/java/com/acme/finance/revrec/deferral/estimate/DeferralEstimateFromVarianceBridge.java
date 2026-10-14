package com.acme.finance.revrec.deferral.estimate;

import com.acme.finance.revrec.contract.variance.ContractCheckpointPolicies;
import com.acme.finance.revrec.contract.variance.ContractVariance;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DeferralEstimateFromVarianceBridge {
    private DeferralEstimateFromVarianceBridge() {}

    public static Map<String, Double> summarizeContractVariancesForEstimate(List<ContractVariance> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ContractVariance item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<DeferralEstimate> deriveDeferralEstimatesFromVariance(List<ContractVariance> items) {
        List<DeferralEstimate> out = new ArrayList<>();
        for (ContractVariance item : items) {
            DeferralEstimate derived = DeferralEstimates.newDeferralEstimate(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String mergeDeferralEstimate(DeferralEstimate item) {
        return ContractCheckpointPolicies.normalizeContractCheckpointCode(item.getCode());
    }
}
