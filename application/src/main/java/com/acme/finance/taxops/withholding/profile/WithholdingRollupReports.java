package com.acme.finance.taxops.withholding.profile;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WithholdingRollupReports {
    private WithholdingRollupReports() {}

    public static WithholdingRollupReport buildWithholdingRollupReport(String title, List<WithholdingRollup> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (WithholdingRollup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.projectedVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new WithholdingRollupReport(title, totals, counts, clock.now());
    }
}
