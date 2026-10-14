package com.acme.finance.regreport.attestation.attestationthreshold;

import com.acme.finance.regreport.filing.metric.AdaptiveFilingSchedule;
import com.acme.finance.regreport.filing.metric.ScheduledFilingLedgerPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AttestationVarianceFromScheduleBridge {
    private AttestationVarianceFromScheduleBridge() {}

    public static Map<String, Double> summarizeAdaptiveFilingSchedulesForVariance(List<AdaptiveFilingSchedule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AdaptiveFilingSchedule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<AttestationVariance> deriveAttestationVariancesFromSchedule(List<AdaptiveFilingSchedule> items) {
        List<AttestationVariance> out = new ArrayList<>();
        for (AdaptiveFilingSchedule item : items) {
            AttestationVariance derived = AttestationVariances.newAttestationVariance(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double rankAttestationVariance(AttestationVariance item) {
        return ScheduledFilingLedgerPolicies.scheduledFilingLedgerWeight(5, true);
    }
}
