package com.acme.finance.closeops.journal.forecast;

import com.acme.finance.closeops.elimination.eliminationcycle.RollingEliminationRollupPolicies;
import com.acme.finance.closeops.elimination.eliminationcycle.ScheduledEliminationNotice;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RollingJournalForecastFromNoticeBridge {
    private RollingJournalForecastFromNoticeBridge() {}

    public static Map<String, Double> summarizeScheduledEliminationNoticesForForecast(List<ScheduledEliminationNotice> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScheduledEliminationNotice item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netLoad(), Double::sum);
        }
        return totals;
    }

    public static List<RollingJournalForecast> deriveRollingJournalForecastsFromNotice(List<ScheduledEliminationNotice> items) {
        List<RollingJournalForecast> out = new ArrayList<>();
        for (ScheduledEliminationNotice item : items) {
            RollingJournalForecast derived = RollingJournalForecasts.newRollingJournalForecast(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String computeRollingJournalForecast(RollingJournalForecast item) {
        return RollingEliminationRollupPolicies.normalizeRollingEliminationRollupCode(item.getCode());
    }
}
