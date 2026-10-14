package com.acme.finance.regreport.filing.snapshot;

import com.acme.finance.regreport.attestation.attestationthreshold.AttestationAdjustmentPolicies;
import com.acme.finance.regreport.attestation.attestationthreshold.AttestationOverride;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RegionalFilingSnapshotFromOverrideBridge {
    private RegionalFilingSnapshotFromOverrideBridge() {}

    public static Map<String, Double> summarizeAttestationOverridesForSnapshot(List<AttestationOverride> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AttestationOverride item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<RegionalFilingSnapshot> deriveRegionalFilingSnapshotsFromOverride(List<AttestationOverride> items) {
        List<RegionalFilingSnapshot> out = new ArrayList<>();
        for (AttestationOverride item : items) {
            RegionalFilingSnapshot derived = RegionalFilingSnapshots.newRegionalFilingSnapshot(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String planRegionalFilingSnapshot(RegionalFilingSnapshot item) {
        return AttestationAdjustmentPolicies.attestationAdjustmentBucket(item.effectiveLoad());
    }
}
