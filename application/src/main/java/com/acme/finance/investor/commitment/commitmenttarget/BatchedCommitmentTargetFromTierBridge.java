package com.acme.finance.investor.commitment.commitmenttarget;

import com.acme.finance.investor.distribution.adjustment.DistributionAdjustmentPolicies;
import com.acme.finance.investor.distribution.adjustment.DistributionTier;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BatchedCommitmentTargetFromTierBridge {
    private BatchedCommitmentTargetFromTierBridge() {}

    public static Map<String, Double> summarizeDistributionTiersForTarget(List<DistributionTier> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DistributionTier item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<BatchedCommitmentTarget> deriveBatchedCommitmentTargetsFromTier(List<DistributionTier> items) {
        List<BatchedCommitmentTarget> out = new ArrayList<>();
        for (DistributionTier item : items) {
            BatchedCommitmentTarget derived = BatchedCommitmentTargets.newBatchedCommitmentTarget(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String mergeBatchedCommitmentTarget(BatchedCommitmentTarget item) {
        return DistributionAdjustmentPolicies.distributionAdjustmentBucket(item.netValue());
    }
}
