package com.acme.finance.regreport.statutoryreturn.request;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class LegacyStatutoryReturnReservationReports {
    private LegacyStatutoryReturnReservationReports() {}

    public static LegacyStatutoryReturnReservationReport buildLegacyStatutoryReturnReservationReport(String title, List<LegacyStatutoryReturnReservation> items, Clock clock) {
        Map<String, List<LegacyStatutoryReturnReservation>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<LegacyStatutoryReturnReservation>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<LegacyStatutoryReturnReservation> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.projectedExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new LegacyStatutoryReturnReservationReport(title, totals, counts, clock.now());
    }
}
