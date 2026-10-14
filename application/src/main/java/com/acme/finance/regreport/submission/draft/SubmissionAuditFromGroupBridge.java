package com.acme.finance.regreport.submission.draft;

import com.acme.finance.regreport.attestation.baseline.AttestationGroup;
import com.acme.finance.regreport.attestation.baseline.AttestationGroupPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SubmissionAuditFromGroupBridge {
    private SubmissionAuditFromGroupBridge() {}

    public static Map<String, Double> summarizeAttestationGroupsForAudit(List<AttestationGroup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AttestationGroup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<SubmissionAudit> deriveSubmissionAuditsFromGroup(List<AttestationGroup> items) {
        List<SubmissionAudit> out = new ArrayList<>();
        for (AttestationGroup item : items) {
            SubmissionAudit derived = SubmissionAudits.newSubmissionAudit(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String resolveSubmissionAudit(SubmissionAudit item) {
        return AttestationGroupPolicies.attestationGroupBucket(item.effectiveVolume());
    }
}
