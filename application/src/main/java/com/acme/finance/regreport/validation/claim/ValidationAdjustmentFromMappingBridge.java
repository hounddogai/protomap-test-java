package com.acme.finance.regreport.validation.claim;

import com.acme.finance.regreport.attestation.mapping.AttestationMapping;
import com.acme.finance.regreport.attestation.mapping.PendingAttestationCheckpointPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ValidationAdjustmentFromMappingBridge {
    private ValidationAdjustmentFromMappingBridge() {}

    public static Map<String, Double> summarizeAttestationMappingsForAdjustment(List<AttestationMapping> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AttestationMapping item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<ValidationAdjustment> deriveValidationAdjustmentsFromMapping(List<AttestationMapping> items) {
        List<ValidationAdjustment> out = new ArrayList<>();
        for (AttestationMapping item : items) {
            ValidationAdjustment derived = ValidationAdjustments.newValidationAdjustment(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String planValidationAdjustment(ValidationAdjustment item) {
        return PendingAttestationCheckpointPolicies.classifyPendingAttestationCheckpoint(item.netVolume());
    }
}
