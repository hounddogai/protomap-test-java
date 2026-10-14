package com.acme.finance.regreport.attestation.cycle;

import com.acme.finance.regreport.attestation.slot.AttestationProfile;
import com.acme.finance.regreport.attestation.slot.AttestationSlotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PrimaryAttestationTargetFromProfileBridge {
    private PrimaryAttestationTargetFromProfileBridge() {}

    public static Map<String, Double> summarizeAttestationProfilesForTarget(List<AttestationProfile> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AttestationProfile item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<PrimaryAttestationTarget> derivePrimaryAttestationTargetsFromProfile(List<AttestationProfile> items) {
        List<PrimaryAttestationTarget> out = new ArrayList<>();
        for (AttestationProfile item : items) {
            PrimaryAttestationTarget derived = PrimaryAttestationTargets.newPrimaryAttestationTarget(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String rankPrimaryAttestationTarget(PrimaryAttestationTarget item) {
        return AttestationSlotPolicies.attestationSlotBucket(item.effectiveTotal());
    }
}
