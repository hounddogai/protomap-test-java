package com.acme.finance.regreport.statutoryreturn.threshold;

import com.acme.finance.regreport.attestation.metric.AttestationMetric;
import com.acme.finance.regreport.attestation.metric.StrictAttestationClaimPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CappedStatutoryReturnVarianceFromMetricBridge {
    private CappedStatutoryReturnVarianceFromMetricBridge() {}

    public static Map<String, Double> summarizeAttestationMetricsForVariance(List<AttestationMetric> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AttestationMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<CappedStatutoryReturnVariance> deriveCappedStatutoryReturnVariancesFromMetric(List<AttestationMetric> items) {
        List<CappedStatutoryReturnVariance> out = new ArrayList<>();
        for (AttestationMetric item : items) {
            CappedStatutoryReturnVariance derived = CappedStatutoryReturnVariances.newCappedStatutoryReturnVariance(
                    item.getCode() + "-copy",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double normalizeCappedStatutoryReturnVariance(CappedStatutoryReturnVariance item) {
        return StrictAttestationClaimPolicies.strictAttestationClaimWeight(4, true);
    }
}
