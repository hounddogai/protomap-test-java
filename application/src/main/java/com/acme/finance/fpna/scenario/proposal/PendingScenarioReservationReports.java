package com.acme.finance.fpna.scenario.proposal;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class PendingScenarioReservationReports {
    private PendingScenarioReservationReports() {}

    public static PendingScenarioReservationReport buildPendingScenarioReservationReport(String title, List<PendingScenarioReservation> items, Clock clock) {
        Map<String, List<PendingScenarioReservation>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<PendingScenarioReservation>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<PendingScenarioReservation> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.projectedTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new PendingScenarioReservationReport(title, totals, counts, clock.now());
    }
}
