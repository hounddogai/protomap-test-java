package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalCashPositionTemplateReports {
    private SeasonalCashPositionTemplateReports() {}

    public static SeasonalCashPositionTemplateReport buildSeasonalCashPositionTemplateReport(String title, List<SeasonalCashPositionTemplate> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (SeasonalCashPositionTemplate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.weightedValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new SeasonalCashPositionTemplateReport(title, totals, counts, clock.now());
    }
}
