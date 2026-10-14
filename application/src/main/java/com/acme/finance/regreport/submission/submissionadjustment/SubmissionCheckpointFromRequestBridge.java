package com.acme.finance.regreport.submission.submissionadjustment;

import com.acme.finance.regreport.attestation.tier.AttestationRequest;
import com.acme.finance.regreport.attestation.tier.AttestationTierPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SubmissionCheckpointFromRequestBridge {
    private SubmissionCheckpointFromRequestBridge() {}

    public static Map<String, Double> summarizeAttestationRequestsForCheckpoint(List<AttestationRequest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AttestationRequest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<SubmissionCheckpoint> deriveSubmissionCheckpointsFromRequest(List<AttestationRequest> items) {
        List<SubmissionCheckpoint> out = new ArrayList<>();
        for (AttestationRequest item : items) {
            SubmissionCheckpoint derived = SubmissionCheckpoints.newSubmissionCheckpoint(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String mergeSubmissionCheckpoint(SubmissionCheckpoint item) {
        return AttestationTierPolicies.normalizeAttestationTierCode(item.getCode());
    }
}
