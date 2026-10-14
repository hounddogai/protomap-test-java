package com.acme.finance.regreport.submission.budget;

import com.acme.finance.regreport.submission.allocation.SubmissionCycle;
import com.acme.finance.regreport.submission.allocation.SubmissionCyclePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SubmissionSlotFromCycleBridge {
    private SubmissionSlotFromCycleBridge() {}

    public static Map<String, Double> summarizeSubmissionCyclesForSlot(List<SubmissionCycle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SubmissionCycle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveExposure(), Double::sum);
        }
        return totals;
    }

    public static List<SubmissionSlot> deriveSubmissionSlotsFromCycle(List<SubmissionCycle> items) {
        List<SubmissionSlot> out = new ArrayList<>();
        for (SubmissionCycle item : items) {
            SubmissionSlot derived = SubmissionSlots.newSubmissionSlot(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double reconcileSubmissionSlot(SubmissionSlot item) {
        return SubmissionCyclePolicies.submissionCycleWeight(3, true);
    }
}
