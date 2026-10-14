package com.acme.finance.regreport.attestation.metric;

import com.acme.finance.regreport.statutoryreturn.metric.StatutoryReturnMetric;
import com.acme.finance.regreport.statutoryreturn.metric.StatutoryReturnSlotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StrictAttestationClaimFromMetricBridge {
    private StrictAttestationClaimFromMetricBridge() {}

    public static Map<String, Double> summarizeStatutoryReturnMetricsForClaim(List<StatutoryReturnMetric> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StatutoryReturnMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<StrictAttestationClaim> deriveStrictAttestationClaimsFromMetric(List<StatutoryReturnMetric> items) {
        List<StrictAttestationClaim> out = new ArrayList<>();
        for (StatutoryReturnMetric item : items) {
            StrictAttestationClaim derived = StrictAttestationClaims.newStrictAttestationClaim(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String balanceStrictAttestationClaim(StrictAttestationClaim item) {
        return StatutoryReturnSlotPolicies.classifyStatutoryReturnSlot(item.adjustedLoad());
    }
}
