package com.acme.finance.leasing.rightofuse.allocation;

import com.acme.finance.leasing.rightofuse.digest.ManualRightOfUseAuditPolicies;
import com.acme.finance.leasing.rightofuse.digest.RegionalRightOfUseBudget;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduledRightOfUseMetricFromBudgetBridge {
    private ScheduledRightOfUseMetricFromBudgetBridge() {}

    public static Map<String, Double> summarizeRegionalRightOfUseBudgetsForMetric(List<RegionalRightOfUseBudget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RegionalRightOfUseBudget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduledRightOfUseMetric> deriveScheduledRightOfUseMetricsFromBudget(List<RegionalRightOfUseBudget> items) {
        List<ScheduledRightOfUseMetric> out = new ArrayList<>();
        for (RegionalRightOfUseBudget item : items) {
            ScheduledRightOfUseMetric derived = ScheduledRightOfUseMetrics.newScheduledRightOfUseMetric(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String computeScheduledRightOfUseMetric(ScheduledRightOfUseMetric item) {
        return ManualRightOfUseAuditPolicies.manualRightOfUseAuditBucket(item.weightedLoad());
    }
}
