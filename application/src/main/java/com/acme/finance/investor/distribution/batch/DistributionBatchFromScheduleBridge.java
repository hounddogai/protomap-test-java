package com.acme.finance.investor.distribution.batch;

import com.acme.finance.investor.commitment.cycle.CommitmentSegmentPolicies;
import com.acme.finance.investor.commitment.cycle.PrimaryCommitmentSchedule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DistributionBatchFromScheduleBridge {
    private DistributionBatchFromScheduleBridge() {}

    public static Map<String, Double> summarizePrimaryCommitmentSchedulesForBatch(List<PrimaryCommitmentSchedule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PrimaryCommitmentSchedule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<DistributionBatch> deriveDistributionBatchesFromSchedule(List<PrimaryCommitmentSchedule> items) {
        List<DistributionBatch> out = new ArrayList<>();
        for (PrimaryCommitmentSchedule item : items) {
            DistributionBatch derived = DistributionBatches.newDistributionBatch(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double projectDistributionBatch(DistributionBatch item) {
        return CommitmentSegmentPolicies.commitmentSegmentWeight(1, true);
    }
}
