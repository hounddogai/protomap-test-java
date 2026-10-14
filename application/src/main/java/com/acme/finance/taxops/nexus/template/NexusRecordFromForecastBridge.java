package com.acme.finance.taxops.nexus.template;

import com.acme.finance.taxops.filing.estimate.FilingEstimatePolicies;
import com.acme.finance.taxops.filing.estimate.GlobalFilingForecast;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class NexusRecordFromForecastBridge {
    private NexusRecordFromForecastBridge() {}

    public static Map<String, Double> summarizeGlobalFilingForecastsForRecord(List<GlobalFilingForecast> items) {
        Map<String, Double> totals = new HashMap<>();
        for (GlobalFilingForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<NexusRecord> deriveNexusRecordsFromForecast(List<GlobalFilingForecast> items) {
        List<NexusRecord> out = new ArrayList<>();
        for (GlobalFilingForecast item : items) {
            NexusRecord derived = NexusRecords.newNexusRecord(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String assignNexusRecord(NexusRecord item) {
        return FilingEstimatePolicies.filingEstimateBucket(item.netLoad());
    }
}
