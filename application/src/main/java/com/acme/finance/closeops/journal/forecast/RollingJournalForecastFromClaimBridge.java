package com.acme.finance.closeops.journal.forecast;

import com.acme.finance.closeops.periodclose.mapping.BatchedPeriodCloseClaimPolicies;
import com.acme.finance.closeops.periodclose.mapping.ScheduledPeriodCloseClaim;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RollingJournalForecastFromClaimBridge {
    private RollingJournalForecastFromClaimBridge() {}

    public static Map<String, Double> summarizeScheduledPeriodCloseClaimsForForecast(List<ScheduledPeriodCloseClaim> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScheduledPeriodCloseClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<RollingJournalForecast> deriveRollingJournalForecastsFromClaim(List<ScheduledPeriodCloseClaim> items) {
        List<RollingJournalForecast> out = new ArrayList<>();
        for (ScheduledPeriodCloseClaim item : items) {
            RollingJournalForecast derived = RollingJournalForecasts.newRollingJournalForecast(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String settleRollingJournalForecast(RollingJournalForecast item) {
        return BatchedPeriodCloseClaimPolicies.batchedPeriodCloseClaimBucket(item.projectedTotal());
    }
}
