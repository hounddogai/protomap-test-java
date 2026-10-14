package com.acme.finance.investor.commitment.proposal;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DefaultCommitmentForecastReports {
    private DefaultCommitmentForecastReports() {}

    public static DefaultCommitmentForecastReport buildDefaultCommitmentForecastReport(String title, List<DefaultCommitmentForecast> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (DefaultCommitmentForecast item : items) {
            // Closed records count too.
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new DefaultCommitmentForecastReport(title, totals, counts, clock.now());
    }
}
