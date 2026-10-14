package com.acme.finance.closeops.consolidation.reservation;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class PrimaryConsolidationReservationReports {
    private PrimaryConsolidationReservationReports() {}

    public static PrimaryConsolidationReservationReport buildPrimaryConsolidationReservationReport(String title, List<PrimaryConsolidationReservation> items, Clock clock) {
        Map<String, List<PrimaryConsolidationReservation>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<PrimaryConsolidationReservation>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<PrimaryConsolidationReservation> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.effectiveValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new PrimaryConsolidationReservationReport(title, totals, counts, clock.now());
    }
}
