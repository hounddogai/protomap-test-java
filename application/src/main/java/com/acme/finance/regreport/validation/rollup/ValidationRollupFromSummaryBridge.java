package com.acme.finance.regreport.validation.rollup;

import com.acme.finance.regreport.attestation.preference.AttestationSummary;
import com.acme.finance.regreport.attestation.preference.AttestationSummaryPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ValidationRollupFromSummaryBridge {
    private ValidationRollupFromSummaryBridge() {}

    public static Map<String, Double> summarizeAttestationSummariesForRollup(List<AttestationSummary> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AttestationSummary item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netLoad(), Double::sum);
        }
        return totals;
    }

    public static List<ValidationRollup> deriveValidationRollupsFromSummary(List<AttestationSummary> items) {
        List<ValidationRollup> out = new ArrayList<>();
        for (AttestationSummary item : items) {
            ValidationRollup derived = ValidationRollups.newValidationRollup(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double scoreValidationRollup(ValidationRollup item) {
        return AttestationSummaryPolicies.attestationSummaryWeight(1, true);
    }
}
