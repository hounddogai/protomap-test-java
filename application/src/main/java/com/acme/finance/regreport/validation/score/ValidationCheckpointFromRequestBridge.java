package com.acme.finance.regreport.validation.score;

import com.acme.finance.regreport.attestation.claim.DefaultAttestationScorePolicies;
import com.acme.finance.regreport.attestation.claim.StrictAttestationRequest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ValidationCheckpointFromRequestBridge {
    private ValidationCheckpointFromRequestBridge() {}

    public static Map<String, Double> summarizeStrictAttestationRequestsForCheckpoint(List<StrictAttestationRequest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictAttestationRequest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<ValidationCheckpoint> deriveValidationCheckpointsFromRequest(List<StrictAttestationRequest> items) {
        List<ValidationCheckpoint> out = new ArrayList<>();
        for (StrictAttestationRequest item : items) {
            ValidationCheckpoint derived = ValidationCheckpoints.newValidationCheckpoint(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String balanceValidationCheckpoint(ValidationCheckpoint item) {
        return DefaultAttestationScorePolicies.defaultAttestationScoreBucket(item.weightedTotal());
    }
}
