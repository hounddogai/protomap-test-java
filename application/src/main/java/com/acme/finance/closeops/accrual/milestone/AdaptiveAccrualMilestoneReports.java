package com.acme.finance.closeops.accrual.milestone;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class AdaptiveAccrualMilestoneReports {
    private AdaptiveAccrualMilestoneReports() {}

    public static AdaptiveAccrualMilestoneReport buildAdaptiveAccrualMilestoneReport(String title, List<AdaptiveAccrualMilestone> items, Clock clock) {
        Map<String, List<AdaptiveAccrualMilestone>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<AdaptiveAccrualMilestone>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<AdaptiveAccrualMilestone> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new AdaptiveAccrualMilestoneReport(title, totals, counts, clock.now());
    }
}
