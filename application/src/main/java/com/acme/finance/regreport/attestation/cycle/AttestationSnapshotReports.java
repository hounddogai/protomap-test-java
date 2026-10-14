package com.acme.finance.regreport.attestation.cycle;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AttestationSnapshotReports {
    private AttestationSnapshotReports() {}

    public static AttestationSnapshotReport buildAttestationSnapshotReport(String title, List<AttestationSnapshot> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AttestationSnapshot item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AttestationSnapshotReport(title, totals, counts, clock.now());
    }
}
