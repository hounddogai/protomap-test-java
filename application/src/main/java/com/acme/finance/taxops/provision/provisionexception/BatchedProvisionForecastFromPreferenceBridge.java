package com.acme.finance.taxops.provision.provisionexception;

import com.acme.finance.taxops.provision.provisionsummary.DefaultProvisionPreference;
import com.acme.finance.taxops.provision.provisionsummary.ProvisionSlotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BatchedProvisionForecastFromPreferenceBridge {
    private BatchedProvisionForecastFromPreferenceBridge() {}

    public static Map<String, Double> summarizeDefaultProvisionPreferencesForForecast(List<DefaultProvisionPreference> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DefaultProvisionPreference item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<BatchedProvisionForecast> deriveBatchedProvisionForecastsFromPreference(List<DefaultProvisionPreference> items) {
        List<BatchedProvisionForecast> out = new ArrayList<>();
        for (DefaultProvisionPreference item : items) {
            BatchedProvisionForecast derived = BatchedProvisionForecasts.newBatchedProvisionForecast(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String balanceBatchedProvisionForecast(BatchedProvisionForecast item) {
        return ProvisionSlotPolicies.provisionSlotBucket(item.netValue());
    }
}
