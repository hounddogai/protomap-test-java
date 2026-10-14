package com.acme.finance.spendctl.policybreach.baseline;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredPolicyBreachReservationReports {
    private TieredPolicyBreachReservationReports() {}

    public static TieredPolicyBreachReservationReport buildTieredPolicyBreachReservationReport(String title, List<TieredPolicyBreachReservation> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (TieredPolicyBreachReservation item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new TieredPolicyBreachReservationReport(title, totals, counts, clock.now());
    }
}
