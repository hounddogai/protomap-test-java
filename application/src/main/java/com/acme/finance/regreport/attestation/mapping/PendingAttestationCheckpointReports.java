package com.acme.finance.regreport.attestation.mapping;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingAttestationCheckpointReports {
    private PendingAttestationCheckpointReports() {}

    public static PendingAttestationCheckpointReport buildPendingAttestationCheckpointReport(String title, List<PendingAttestationCheckpoint> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PendingAttestationCheckpoint item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PendingAttestationCheckpointReport(title, totals, counts, clock.now());
    }
}
