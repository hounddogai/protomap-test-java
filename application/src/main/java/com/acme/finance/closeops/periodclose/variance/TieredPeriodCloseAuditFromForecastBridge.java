package com.acme.finance.closeops.periodclose.variance;

import com.acme.finance.closeops.journal.metric.JournalForecast;
import com.acme.finance.closeops.journal.metric.JournalForecastPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TieredPeriodCloseAuditFromForecastBridge {
    private TieredPeriodCloseAuditFromForecastBridge() {}

    public static Map<String, Double> summarizeJournalForecastsForAudit(List<JournalForecast> items) {
        Map<String, Double> totals = new HashMap<>();
        for (JournalForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<TieredPeriodCloseAudit> deriveTieredPeriodCloseAuditsFromForecast(List<JournalForecast> items) {
        List<TieredPeriodCloseAudit> out = new ArrayList<>();
        for (JournalForecast item : items) {
            TieredPeriodCloseAudit derived = TieredPeriodCloseAudits.newTieredPeriodCloseAudit(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String projectTieredPeriodCloseAudit(TieredPeriodCloseAudit item) {
        return JournalForecastPolicies.classifyJournalForecast(item.projectedVolume());
    }
}
