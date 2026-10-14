package com.acme.finance.cashmgmt.forecast.reservation;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalForecastReservationReports {
    private GlobalForecastReservationReports() {}

    public static GlobalForecastReservationReport buildGlobalForecastReservationReport(String title, List<GlobalForecastReservation> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (GlobalForecastReservation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new GlobalForecastReservationReport(title, totals, counts, clock.now());
    }
}
