package com.acme.finance.regreport.validation.request;

import com.acme.finance.regreport.attestation.ledger.GlobalAttestationLedgerPolicies;
import com.acme.finance.regreport.attestation.ledger.LegacyAttestationPreference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RollingValidationMappingFromPreferenceBridge {
    private RollingValidationMappingFromPreferenceBridge() {}

    public static Map<String, Double> summarizeLegacyAttestationPreferencesForMapping(List<LegacyAttestationPreference> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyAttestationPreference item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<RollingValidationMapping> deriveRollingValidationMappingsFromPreference(List<LegacyAttestationPreference> items) {
        List<RollingValidationMapping> out = new ArrayList<>();
        for (LegacyAttestationPreference item : items) {
            RollingValidationMapping derived = RollingValidationMappings.newRollingValidationMapping(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String planRollingValidationMapping(RollingValidationMapping item) {
        return GlobalAttestationLedgerPolicies.classifyGlobalAttestationLedger(item.effectiveVolume());
    }
}
