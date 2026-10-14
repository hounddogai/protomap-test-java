package com.acme.finance.leasing.remeasurement.quota;

import com.acme.finance.leasing.rightofuse.proposal.RightOfUseMappingPolicies;
import com.acme.finance.leasing.rightofuse.proposal.RightOfUseProposal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WeightedRemeasurementBatchFromProposalBridge {
    private WeightedRemeasurementBatchFromProposalBridge() {}

    public static Map<String, Double> summarizeRightOfUseProposalsForBatch(List<RightOfUseProposal> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RightOfUseProposal item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<WeightedRemeasurementBatch> deriveWeightedRemeasurementBatchesFromProposal(List<RightOfUseProposal> items) {
        List<WeightedRemeasurementBatch> out = new ArrayList<>();
        for (RightOfUseProposal item : items) {
            WeightedRemeasurementBatch derived = WeightedRemeasurementBatches.newWeightedRemeasurementBatch(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileWeightedRemeasurementBatch(WeightedRemeasurementBatch item) {
        return RightOfUseMappingPolicies.rightOfUseMappingBucket(item.projectedLoad());
    }
}
