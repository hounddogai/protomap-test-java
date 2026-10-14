package com.acme.finance.regreport.attestation.target;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AttestationCycleReports {
    private AttestationCycleReports() {}

    public static AttestationCycleReport buildAttestationCycleReport(String title, List<AttestationCycle> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AttestationCycle item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AttestationCycleReport(title, totals, counts, clock.now());
    }
}
