package com.acme.finance.regreport.attestation.group;

import com.acme.finance.regreport.submission.draft.WeightedSubmissionCycle;
import com.acme.finance.regreport.submission.draft.WeightedSubmissionCyclePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduledAttestationBaselineFromCycleBridge {
    private ScheduledAttestationBaselineFromCycleBridge() {}

    public static Map<String, Double> summarizeWeightedSubmissionCyclesForBaseline(List<WeightedSubmissionCycle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WeightedSubmissionCycle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduledAttestationBaseline> deriveScheduledAttestationBaselinesFromCycle(List<WeightedSubmissionCycle> items) {
        List<ScheduledAttestationBaseline> out = new ArrayList<>();
        for (WeightedSubmissionCycle item : items) {
            ScheduledAttestationBaseline derived = ScheduledAttestationBaselines.newScheduledAttestationBaseline(
                    item.getCode() + "-next",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static double balanceScheduledAttestationBaseline(ScheduledAttestationBaseline item) {
        return WeightedSubmissionCyclePolicies.weightedSubmissionCycleWeight(9, true);
    }
}
