package com.acme.finance.closeops.accrual.quota;

import com.acme.finance.closeops.journal.journalmapping.AdaptiveJournalMappingPolicies;
import com.acme.finance.closeops.journal.journalmapping.TieredJournalForecast;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StrictAccrualTargetFromForecastBridge {
    private StrictAccrualTargetFromForecastBridge() {}

    public static Map<String, Double> summarizeTieredJournalForecastsForTarget(List<TieredJournalForecast> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TieredJournalForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<StrictAccrualTarget> deriveStrictAccrualTargetsFromForecast(List<TieredJournalForecast> items) {
        List<StrictAccrualTarget> out = new ArrayList<>();
        for (TieredJournalForecast item : items) {
            StrictAccrualTarget derived = StrictAccrualTargets.newStrictAccrualTarget(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeStrictAccrualTarget(StrictAccrualTarget item) {
        return AdaptiveJournalMappingPolicies.normalizeAdaptiveJournalMappingCode(item.getCode());
    }
}
