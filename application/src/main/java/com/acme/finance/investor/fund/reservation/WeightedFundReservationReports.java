package com.acme.finance.investor.fund.reservation;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedFundReservationReports {
    private WeightedFundReservationReports() {}

    public static WeightedFundReservationReport buildWeightedFundReservationReport(String title, List<WeightedFundReservation> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (WeightedFundReservation item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.weightedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new WeightedFundReservationReport(title, totals, counts, clock.now());
    }
}
