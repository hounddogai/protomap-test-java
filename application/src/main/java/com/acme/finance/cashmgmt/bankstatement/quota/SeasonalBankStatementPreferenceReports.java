package com.acme.finance.cashmgmt.bankstatement.quota;

import com.acme.finance.kit.clock.Clock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalBankStatementPreferenceReports {
    private SeasonalBankStatementPreferenceReports() {}

    public static SeasonalBankStatementPreferenceReport buildSeasonalBankStatementPreferenceReport(String title, List<SeasonalBankStatementPreference> items, Clock clock) {
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (SeasonalBankStatementPreference item : items) {
            if (item.isTerminal()) {
                continue;
            }
            String key = item.groupKey();
            totals.merge(key, item.measuredValue(), Double::sum);
            counts.merge(key, 1, Integer::sum);
        }
        return new SeasonalBankStatementPreferenceReport(title, totals, counts, clock.now());
    }
}
