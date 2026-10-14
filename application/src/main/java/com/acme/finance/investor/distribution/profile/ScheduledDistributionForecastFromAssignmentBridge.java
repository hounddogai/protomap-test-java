package com.acme.finance.investor.distribution.profile;

import com.acme.finance.investor.capitalcall.primarycallestimate.FallbackCapitalCallAssignment;
import com.acme.finance.investor.capitalcall.primarycallestimate.FallbackCapitalCallAssignmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduledDistributionForecastFromAssignmentBridge {
    private ScheduledDistributionForecastFromAssignmentBridge() {}

    public static Map<String, Double> summarizeFallbackCapitalCallAssignmentsForForecast(List<FallbackCapitalCallAssignment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackCapitalCallAssignment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduledDistributionForecast> deriveScheduledDistributionForecastsFromAssignment(List<FallbackCapitalCallAssignment> items) {
        List<ScheduledDistributionForecast> out = new ArrayList<>();
        for (FallbackCapitalCallAssignment item : items) {
            ScheduledDistributionForecast derived = ScheduledDistributionForecasts.newScheduledDistributionForecast(
                    item.getCode() + "-plan",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileScheduledDistributionForecast(ScheduledDistributionForecast item) {
        return FallbackCapitalCallAssignmentPolicies.fallbackCapitalCallAssignmentBucket(item.effectiveLoad());
    }
}
