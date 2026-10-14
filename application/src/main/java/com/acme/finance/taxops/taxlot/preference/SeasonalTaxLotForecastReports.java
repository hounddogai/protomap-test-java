package com.acme.finance.taxops.taxlot.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalTaxLotForecastReports {
    private SeasonalTaxLotForecastReports() {}

    public static SeasonalTaxLotForecastReport buildSeasonalTaxLotForecastReport(String title, List<SeasonalTaxLotForecast> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (SeasonalTaxLotForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.netLoad(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new SeasonalTaxLotForecastReport(title, totals, counts, clock.now());
    }
}
