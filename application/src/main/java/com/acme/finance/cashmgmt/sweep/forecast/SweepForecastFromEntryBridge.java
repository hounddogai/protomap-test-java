package com.acme.finance.cashmgmt.sweep.forecast;

import com.acme.finance.cashmgmt.cashposition.template.CashPositionAssignmentPolicies;
import com.acme.finance.cashmgmt.cashposition.template.CashPositionEntry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SweepForecastFromEntryBridge {
    private SweepForecastFromEntryBridge() {}

    public static Map<String, Double> summarizeCashPositionEntriesForForecast(List<CashPositionEntry> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CashPositionEntry item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<SweepForecast> deriveSweepForecastsFromEntry(List<CashPositionEntry> items) {
        List<SweepForecast> out = new ArrayList<>();
        for (CashPositionEntry item : items) {
            SweepForecast derived = SweepForecasts.newSweepForecast(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double reconcileSweepForecast(SweepForecast item) {
        return CashPositionAssignmentPolicies.cashPositionAssignmentWeight(9, true);
    }
}
