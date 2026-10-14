package com.acme.finance.regreport.attestation.attestationclaim;

import com.acme.finance.regreport.filing.baseline.FallbackFilingSchedule;
import com.acme.finance.regreport.filing.baseline.FallbackFilingSchedulePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DefaultAttestationClaimFromScheduleBridge {
    private DefaultAttestationClaimFromScheduleBridge() {}

    public static Map<String, Double> summarizeFallbackFilingSchedulesForClaim(List<FallbackFilingSchedule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackFilingSchedule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<DefaultAttestationClaim> deriveDefaultAttestationClaimsFromSchedule(List<FallbackFilingSchedule> items) {
        List<DefaultAttestationClaim> out = new ArrayList<>();
        for (FallbackFilingSchedule item : items) {
            DefaultAttestationClaim derived = DefaultAttestationClaims.newDefaultAttestationClaim(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String normalizeDefaultAttestationClaim(DefaultAttestationClaim item) {
        return FallbackFilingSchedulePolicies.classifyFallbackFilingSchedule(item.projectedTotal());
    }
}
