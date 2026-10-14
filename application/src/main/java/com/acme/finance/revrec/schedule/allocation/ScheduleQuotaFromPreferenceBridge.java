package com.acme.finance.revrec.schedule.allocation;

import com.acme.finance.revrec.schedule.group.SchedulePreference;
import com.acme.finance.revrec.schedule.group.ScheduleScorePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduleQuotaFromPreferenceBridge {
    private ScheduleQuotaFromPreferenceBridge() {}

    public static Map<String, Double> summarizeSchedulePreferencesForQuota(List<SchedulePreference> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SchedulePreference item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduleQuota> deriveScheduleQuotasFromPreference(List<SchedulePreference> items) {
        List<ScheduleQuota> out = new ArrayList<>();
        for (SchedulePreference item : items) {
            ScheduleQuota derived = ScheduleQuotas.newScheduleQuota(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String balanceScheduleQuota(ScheduleQuota item) {
        return ScheduleScorePolicies.classifyScheduleScore(item.projectedLoad());
    }
}
