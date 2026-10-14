package com.acme.finance.regreport.attestation.slot;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AttestationCheckpointReports {
    private AttestationCheckpointReports() {}

    public static AttestationCheckpointReport buildAttestationCheckpointReport(String title, List<AttestationCheckpoint> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AttestationCheckpoint item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AttestationCheckpointReport(title, totals, counts, clock.now());
    }
}
