package com.acme.finance.revrec.contract.quota;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyContractForecastReports {
    private LegacyContractForecastReports() {}

    public static LegacyContractForecastReport buildLegacyContractForecastReport(String title, List<LegacyContractForecast> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (LegacyContractForecast item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.netVolume(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new LegacyContractForecastReport(title, totals, counts, clock.now());
    }
}
