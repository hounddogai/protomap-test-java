package com.acme.finance.revrec.billing.billingsegment;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictBillingSlotReports {
    private StrictBillingSlotReports() {}

    public static StrictBillingSlotReport buildStrictBillingSlotReport(String title, List<StrictBillingSlot> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (StrictBillingSlot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new StrictBillingSlotReport(title, totals, counts, clock.now());
    }
}
