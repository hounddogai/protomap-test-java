package com.acme.finance.investor.allocation.assignment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AllocationReservationReports {
    private AllocationReservationReports() {}

    public static AllocationReservationReport buildAllocationReservationReport(String title, List<AllocationReservation> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (AllocationReservation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new AllocationReservationReport(title, totals, counts, clock.now());
    }
}
