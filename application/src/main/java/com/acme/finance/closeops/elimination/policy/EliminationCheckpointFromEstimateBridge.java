package com.acme.finance.closeops.elimination.policy;

import com.acme.finance.closeops.periodclose.estimate.PeriodCloseEstimate;
import com.acme.finance.closeops.periodclose.estimate.PeriodCloseEstimatePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class EliminationCheckpointFromEstimateBridge {
    private EliminationCheckpointFromEstimateBridge() {}

    public static Map<String, Double> summarizePeriodCloseEstimatesForCheckpoint(List<PeriodCloseEstimate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PeriodCloseEstimate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<EliminationCheckpoint> deriveEliminationCheckpointsFromEstimate(List<PeriodCloseEstimate> items) {
        List<EliminationCheckpoint> out = new ArrayList<>();
        for (PeriodCloseEstimate item : items) {
            EliminationCheckpoint derived = EliminationCheckpoints.newEliminationCheckpoint(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double applyEliminationCheckpoint(EliminationCheckpoint item) {
        return PeriodCloseEstimatePolicies.periodCloseEstimateWeight(5, true);
    }
}
