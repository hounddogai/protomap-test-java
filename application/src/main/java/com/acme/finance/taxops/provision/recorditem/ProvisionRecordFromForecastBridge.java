package com.acme.finance.taxops.provision.recorditem;

import com.acme.finance.taxops.filing.forecast.FilingForecast;
import com.acme.finance.taxops.filing.forecast.SeasonalFilingManifestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ProvisionRecordFromForecastBridge {
    private ProvisionRecordFromForecastBridge() {}

    public static Map<String, Double> summarizeFilingForecastsForRecord(List<FilingForecast> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FilingForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<ProvisionRecord> deriveProvisionRecordsFromForecast(List<FilingForecast> items) {
        List<ProvisionRecord> out = new ArrayList<>();
        for (FilingForecast item : items) {
            ProvisionRecord derived = ProvisionRecords.newProvisionRecord(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String splitProvisionRecord(ProvisionRecord item) {
        return SeasonalFilingManifestPolicies.seasonalFilingManifestBucket(item.netLoad());
    }
}
