package com.acme.finance.regreport.attestation.mapping;

import com.acme.finance.regreport.statutoryreturn.cycle.ManualStatutoryReturnEstimatePolicies;
import com.acme.finance.regreport.statutoryreturn.cycle.StrictStatutoryReturnThreshold;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AttestationMappingFromThresholdBridge {
    private AttestationMappingFromThresholdBridge() {}

    public static Map<String, Double> summarizeStrictStatutoryReturnThresholdsForMapping(List<StrictStatutoryReturnThreshold> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictStatutoryReturnThreshold item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<AttestationMapping> deriveAttestationMappingsFromThreshold(List<StrictStatutoryReturnThreshold> items) {
        List<AttestationMapping> out = new ArrayList<>();
        for (StrictStatutoryReturnThreshold item : items) {
            AttestationMapping derived = AttestationMappings.newAttestationMapping(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double projectAttestationMapping(AttestationMapping item) {
        return ManualStatutoryReturnEstimatePolicies.manualStatutoryReturnEstimateWeight(4, true);
    }
}
