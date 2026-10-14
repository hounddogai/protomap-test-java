package com.acme.finance.regreport.validation.group;

import com.acme.finance.regreport.submission.reservation.SubmissionReservationPolicies;
import com.acme.finance.regreport.submission.reservation.SubmissionSnapshot;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ValidationRuleFromSnapshotBridge {
    private ValidationRuleFromSnapshotBridge() {}

    public static Map<String, Double> summarizeSubmissionSnapshotsForRule(List<SubmissionSnapshot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SubmissionSnapshot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<ValidationRule> deriveValidationRulesFromSnapshot(List<SubmissionSnapshot> items) {
        List<ValidationRule> out = new ArrayList<>();
        for (SubmissionSnapshot item : items) {
            ValidationRule derived = ValidationRules.newValidationRule(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String projectValidationRule(ValidationRule item) {
        return SubmissionReservationPolicies.submissionReservationBucket(item.effectiveLoad());
    }
}
