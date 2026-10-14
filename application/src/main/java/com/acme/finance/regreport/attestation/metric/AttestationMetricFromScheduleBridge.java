package com.acme.finance.regreport.attestation.metric;

import com.acme.finance.regreport.attestation.schedule.AttestationLedgerPolicies;
import com.acme.finance.regreport.attestation.schedule.AttestationSchedule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AttestationMetricFromScheduleBridge {
    private AttestationMetricFromScheduleBridge() {}

    public static Map<String, Double> summarizeAttestationSchedulesForMetric(List<AttestationSchedule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AttestationSchedule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<AttestationMetric> deriveAttestationMetricsFromSchedule(List<AttestationSchedule> items) {
        List<AttestationMetric> out = new ArrayList<>();
        for (AttestationSchedule item : items) {
            AttestationMetric derived = AttestationMetrics.newAttestationMetric(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String mergeAttestationMetric(AttestationMetric item) {
        return AttestationLedgerPolicies.attestationLedgerBucket(item.weightedTotal());
    }
}
