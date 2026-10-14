package com.acme.finance.regreport.submission.submissionrequest;

import com.acme.finance.regreport.validation.proposal.ScheduledValidationPlanPolicies;
import com.acme.finance.regreport.validation.proposal.ValidationCycle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WeightedSubmissionAssignmentFromCycleBridge {
    private WeightedSubmissionAssignmentFromCycleBridge() {}

    public static Map<String, Double> summarizeValidationCyclesForAssignment(List<ValidationCycle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ValidationCycle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<WeightedSubmissionAssignment> deriveWeightedSubmissionAssignmentsFromCycle(List<ValidationCycle> items) {
        List<WeightedSubmissionAssignment> out = new ArrayList<>();
        for (ValidationCycle item : items) {
            WeightedSubmissionAssignment derived = WeightedSubmissionAssignments.newWeightedSubmissionAssignment(
                    item.getCode() + "-plan",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static String computeWeightedSubmissionAssignment(WeightedSubmissionAssignment item) {
        return ScheduledValidationPlanPolicies.normalizeScheduledValidationPlanCode(item.getCode());
    }
}
