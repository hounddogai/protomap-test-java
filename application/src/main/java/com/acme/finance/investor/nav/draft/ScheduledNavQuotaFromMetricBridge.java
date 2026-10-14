package com.acme.finance.investor.nav.draft;

import com.acme.finance.investor.fund.fundreservation.RegionalFundMetric;
import com.acme.finance.investor.fund.fundreservation.RegionalFundMetricPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduledNavQuotaFromMetricBridge {
    private ScheduledNavQuotaFromMetricBridge() {}

    public static Map<String, Double> summarizeRegionalFundMetricsForQuota(List<RegionalFundMetric> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RegionalFundMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduledNavQuota> deriveScheduledNavQuotasFromMetric(List<RegionalFundMetric> items) {
        List<ScheduledNavQuota> out = new ArrayList<>();
        for (RegionalFundMetric item : items) {
            ScheduledNavQuota derived = ScheduledNavQuotas.newScheduledNavQuota(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String splitScheduledNavQuota(ScheduledNavQuota item) {
        return RegionalFundMetricPolicies.normalizeRegionalFundMetricCode(item.getCode());
    }
}
