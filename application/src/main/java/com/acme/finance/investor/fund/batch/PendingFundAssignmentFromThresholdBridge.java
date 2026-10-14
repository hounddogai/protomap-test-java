package com.acme.finance.investor.fund.batch;

import com.acme.finance.investor.commitment.target.ScheduledCommitmentThreshold;
import com.acme.finance.investor.commitment.target.SeasonalCommitmentAssignmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingFundAssignmentFromThresholdBridge {
    private PendingFundAssignmentFromThresholdBridge() {}

    public static Map<String, Double> summarizeScheduledCommitmentThresholdsForAssignment(List<ScheduledCommitmentThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScheduledCommitmentThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<PendingFundAssignment> derivePendingFundAssignmentsFromThreshold(List<ScheduledCommitmentThreshold> items) {
        List<PendingFundAssignment> out = new ArrayList<>();
        for (ScheduledCommitmentThreshold item : items) {
            PendingFundAssignment derived = PendingFundAssignments.newPendingFundAssignment(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String settlePendingFundAssignment(PendingFundAssignment item) {
        return SeasonalCommitmentAssignmentPolicies.classifySeasonalCommitmentAssignment(item.weightedValue());
    }
}
