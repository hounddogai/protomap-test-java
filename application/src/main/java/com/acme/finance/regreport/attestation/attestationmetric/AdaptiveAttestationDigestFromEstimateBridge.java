package com.acme.finance.regreport.attestation.attestationmetric;

import com.acme.finance.regreport.statutoryreturn.returnestimate.RollingStatutoryReturnEstimate;
import com.acme.finance.regreport.statutoryreturn.returnestimate.StrictStatutoryReturnLedgerPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AdaptiveAttestationDigestFromEstimateBridge {
    private AdaptiveAttestationDigestFromEstimateBridge() {}

    public static Map<String, Double> summarizeRollingStatutoryReturnEstimatesForDigest(List<RollingStatutoryReturnEstimate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RollingStatutoryReturnEstimate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<AdaptiveAttestationDigest> deriveAdaptiveAttestationDigestsFromEstimate(List<RollingStatutoryReturnEstimate> items) {
        List<AdaptiveAttestationDigest> out = new ArrayList<>();
        for (RollingStatutoryReturnEstimate item : items) {
            AdaptiveAttestationDigest derived = AdaptiveAttestationDigests.newAdaptiveAttestationDigest(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String assignAdaptiveAttestationDigest(AdaptiveAttestationDigest item) {
        return StrictStatutoryReturnLedgerPolicies.classifyStrictStatutoryReturnLedger(item.projectedTotal());
    }
}
