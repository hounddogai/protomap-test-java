package com.acme.finance.closeops.elimination.slot;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingEliminationSlotReports {
    private PendingEliminationSlotReports() {}

    public static PendingEliminationSlotReport buildPendingEliminationSlotReport(String title, List<PendingEliminationSlot> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (PendingEliminationSlot item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.adjustedLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new PendingEliminationSlotReport(title, totals, counts, clock.now());
    }
}
