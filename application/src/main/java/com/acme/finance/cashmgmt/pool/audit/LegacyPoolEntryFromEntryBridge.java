package com.acme.finance.cashmgmt.pool.audit;

import com.acme.finance.cashmgmt.forecast.forecastsegment.ForecastEntry;
import com.acme.finance.cashmgmt.forecast.forecastsegment.ForecastMilestonePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LegacyPoolEntryFromEntryBridge {
    private LegacyPoolEntryFromEntryBridge() {}

    public static Map<String, Double> summarizeForecastEntriesForEntry(List<ForecastEntry> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ForecastEntry item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<LegacyPoolEntry> deriveLegacyPoolEntriesFromEntry(List<ForecastEntry> items) {
        List<LegacyPoolEntry> out = new ArrayList<>();
        for (ForecastEntry item : items) {
            LegacyPoolEntry derived = LegacyPoolEntries.newLegacyPoolEntry(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String settleLegacyPoolEntry(LegacyPoolEntry item) {
        return ForecastMilestonePolicies.classifyForecastMilestone(item.measuredValue());
    }
}
