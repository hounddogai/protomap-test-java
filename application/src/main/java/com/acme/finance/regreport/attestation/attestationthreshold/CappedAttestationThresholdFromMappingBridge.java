package com.acme.finance.regreport.attestation.attestationthreshold;

import com.acme.finance.regreport.validation.request.RollingValidationMapping;
import com.acme.finance.regreport.validation.request.ValidationReviewPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CappedAttestationThresholdFromMappingBridge {
    private CappedAttestationThresholdFromMappingBridge() {}

    public static Map<String, Double> summarizeRollingValidationMappingsForThreshold(List<RollingValidationMapping> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RollingValidationMapping item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<CappedAttestationThreshold> deriveCappedAttestationThresholdsFromMapping(List<RollingValidationMapping> items) {
        List<CappedAttestationThreshold> out = new ArrayList<>();
        for (RollingValidationMapping item : items) {
            CappedAttestationThreshold derived = CappedAttestationThresholds.newCappedAttestationThreshold(
                    item.getCode() + "-plan",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String computeCappedAttestationThreshold(CappedAttestationThreshold item) {
        return ValidationReviewPolicies.classifyValidationReview(item.weightedTotal());
    }
}
