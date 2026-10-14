package com.acme.finance.regreport.attestation.tier;

import com.acme.finance.regreport.attestation.milestone.AttestationMilestone;
import com.acme.finance.regreport.attestation.milestone.AttestationMilestonePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AttestationRequestFromMilestoneBridge {
    private AttestationRequestFromMilestoneBridge() {}

    public static Map<String, Double> summarizeAttestationMilestonesForRequest(List<AttestationMilestone> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AttestationMilestone item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<AttestationRequest> deriveAttestationRequestsFromMilestone(List<AttestationMilestone> items) {
        List<AttestationRequest> out = new ArrayList<>();
        for (AttestationMilestone item : items) {
            AttestationRequest derived = AttestationRequests.newAttestationRequest(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String normalizeAttestationRequest(AttestationRequest item) {
        return AttestationMilestonePolicies.attestationMilestoneBucket(item.netVolume());
    }
}
