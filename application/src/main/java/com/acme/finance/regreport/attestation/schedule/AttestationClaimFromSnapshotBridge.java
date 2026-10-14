package com.acme.finance.regreport.attestation.schedule;

import com.acme.finance.regreport.submission.reservation.SubmissionSchedulePolicies;
import com.acme.finance.regreport.submission.reservation.SubmissionSnapshot;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AttestationClaimFromSnapshotBridge {
    private AttestationClaimFromSnapshotBridge() {}

    public static Map<String, Double> summarizeSubmissionSnapshotsForClaim(List<SubmissionSnapshot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SubmissionSnapshot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<AttestationClaim> deriveAttestationClaimsFromSnapshot(List<SubmissionSnapshot> items) {
        List<AttestationClaim> out = new ArrayList<>();
        for (SubmissionSnapshot item : items) {
            AttestationClaim derived = AttestationClaims.newAttestationClaim(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeAttestationClaim(AttestationClaim item) {
        return SubmissionSchedulePolicies.normalizeSubmissionScheduleCode(item.getCode());
    }
}
