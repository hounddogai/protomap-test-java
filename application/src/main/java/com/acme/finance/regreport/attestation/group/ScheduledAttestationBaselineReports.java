package com.acme.finance.regreport.attestation.group;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledAttestationBaselineReports {
    private ScheduledAttestationBaselineReports() {}

    public static ScheduledAttestationBaselineReport buildScheduledAttestationBaselineReport(String title, List<ScheduledAttestationBaseline> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (ScheduledAttestationBaseline item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedExposure(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new ScheduledAttestationBaselineReport(title, totals, counts, clock.now());
    }
}
