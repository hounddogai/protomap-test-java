package com.acme.finance.taxops.provision.exception;

import com.acme.finance.taxops.filing.request.FilingMetric;
import com.acme.finance.taxops.filing.request.FilingMetricPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TieredProvisionProfileFromMetricBridge {
    private TieredProvisionProfileFromMetricBridge() {}

    public static Map<String, Double> summarizeFilingMetricsForProfile(List<FilingMetric> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FilingMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<TieredProvisionProfile> deriveTieredProvisionProfilesFromMetric(List<FilingMetric> items) {
        List<TieredProvisionProfile> out = new ArrayList<>();
        for (FilingMetric item : items) {
            TieredProvisionProfile derived = TieredProvisionProfiles.newTieredProvisionProfile(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double deriveTieredProvisionProfile(TieredProvisionProfile item) {
        return FilingMetricPolicies.filingMetricWeight(5, true);
    }
}
