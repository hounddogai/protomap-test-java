package com.acme.finance.taxops.withholding.checkpoint;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WithholdingScoreReports {
    private WithholdingScoreReports() {}

    public static WithholdingScoreReport buildWithholdingScoreReport(String title, List<WithholdingScore> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (WithholdingScore item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.effectiveValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new WithholdingScoreReport(title, totals, counts, clock.now());
    }
}
