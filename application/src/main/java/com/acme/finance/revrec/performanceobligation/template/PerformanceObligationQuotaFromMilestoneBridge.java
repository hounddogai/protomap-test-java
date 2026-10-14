package com.acme.finance.revrec.performanceobligation.template;

import com.acme.finance.revrec.schedule.item.ScheduleItemPolicies;
import com.acme.finance.revrec.schedule.item.TieredScheduleMilestone;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PerformanceObligationQuotaFromMilestoneBridge {
    private PerformanceObligationQuotaFromMilestoneBridge() {}

    public static Map<String, Double> summarizeTieredScheduleMilestonesForQuota(List<TieredScheduleMilestone> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TieredScheduleMilestone item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<PerformanceObligationQuota> derivePerformanceObligationQuotasFromMilestone(List<TieredScheduleMilestone> items) {
        List<PerformanceObligationQuota> out = new ArrayList<>();
        for (TieredScheduleMilestone item : items) {
            PerformanceObligationQuota derived = PerformanceObligationQuotas.newPerformanceObligationQuota(
                    item.getCode() + "-copy",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String classifyPerformanceObligationQuota(PerformanceObligationQuota item) {
        return ScheduleItemPolicies.normalizeScheduleItemCode(item.getCode());
    }
}
