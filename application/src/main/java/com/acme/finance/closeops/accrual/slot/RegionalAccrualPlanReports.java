package com.acme.finance.closeops.accrual.slot;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class RegionalAccrualPlanReports {
    private RegionalAccrualPlanReports() {}

    public static RegionalAccrualPlanReport buildRegionalAccrualPlanReport(String title, List<RegionalAccrualPlan> items, Clock clock) {
        Map<String, List<RegionalAccrualPlan>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<RegionalAccrualPlan>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<RegionalAccrualPlan> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new RegionalAccrualPlanReport(title, totals, counts, clock.now());
    }
}
