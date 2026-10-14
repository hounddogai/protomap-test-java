package com.acme.finance.regreport.submission.digest;

import com.acme.finance.regreport.validation.budget.ManualValidationSlotPolicies;
import com.acme.finance.regreport.validation.budget.WeightedValidationCheckpoint;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SubmissionDigestFromCheckpointBridge {
    private SubmissionDigestFromCheckpointBridge() {}

    public static Map<String, Double> summarizeWeightedValidationCheckpointsForDigest(List<WeightedValidationCheckpoint> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WeightedValidationCheckpoint item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<SubmissionDigest> deriveSubmissionDigestsFromCheckpoint(List<WeightedValidationCheckpoint> items) {
        List<SubmissionDigest> out = new ArrayList<>();
        for (WeightedValidationCheckpoint item : items) {
            SubmissionDigest derived = SubmissionDigests.newSubmissionDigest(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double rankSubmissionDigest(SubmissionDigest item) {
        return ManualValidationSlotPolicies.manualValidationSlotWeight(8, true);
    }
}
