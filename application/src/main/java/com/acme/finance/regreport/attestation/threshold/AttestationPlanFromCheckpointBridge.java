package com.acme.finance.regreport.attestation.threshold;

import com.acme.finance.regreport.submission.submissionadjustment.SubmissionCheckpoint;
import com.acme.finance.regreport.submission.submissionadjustment.SubmissionQuotaPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AttestationPlanFromCheckpointBridge {
    private AttestationPlanFromCheckpointBridge() {}

    public static Map<String, Double> summarizeSubmissionCheckpointsForPlan(List<SubmissionCheckpoint> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SubmissionCheckpoint item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<AttestationPlan> deriveAttestationPlansFromCheckpoint(List<SubmissionCheckpoint> items) {
        List<AttestationPlan> out = new ArrayList<>();
        for (SubmissionCheckpoint item : items) {
            AttestationPlan derived = AttestationPlans.newAttestationPlan(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String assignAttestationPlan(AttestationPlan item) {
        return SubmissionQuotaPolicies.submissionQuotaBucket(item.netVolume());
    }
}
