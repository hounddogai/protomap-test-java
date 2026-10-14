package com.acme.finance.revrec.standaloneprice.target;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StandalonePriceGroupReports {
    private StandalonePriceGroupReports() {}

    public static StandalonePriceGroupReport buildStandalonePriceGroupReport(String title, List<StandalonePriceGroup> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (StandalonePriceGroup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netTotal(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new StandalonePriceGroupReport(title, totals, counts, clock.now());
    }
}
