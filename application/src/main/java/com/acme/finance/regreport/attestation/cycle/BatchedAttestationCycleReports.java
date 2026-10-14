package com.acme.finance.regreport.attestation.cycle;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BatchedAttestationCycleReports {
    private BatchedAttestationCycleReports() {}

    public static BatchedAttestationCycleReport buildBatchedAttestationCycleReport(String title, List<BatchedAttestationCycle> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (BatchedAttestationCycle item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new BatchedAttestationCycleReport(title, totals, counts, clock.now());
    }
}
