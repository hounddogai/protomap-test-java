package com.acme.finance.cashmgmt.forecast.target;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class LenientForecastReservationReports {
    private LenientForecastReservationReports() {}

    public static LenientForecastReservationReport buildLenientForecastReservationReport(String title, List<LenientForecastReservation> items, Clock clock) {
        Map<String, List<LenientForecastReservation>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<LenientForecastReservation>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<LenientForecastReservation> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.projectedExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new LenientForecastReservationReport(title, totals, counts, clock.now());
    }
}
