package com.acme.finance.fpna.headcountplan.tier;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class HeadcountPlanSummaryReports {
    private HeadcountPlanSummaryReports() {}

    public static HeadcountPlanSummaryReport buildHeadcountPlanSummaryReport(String title, List<HeadcountPlanSummary> items, Clock clock) {
        Map<String, List<HeadcountPlanSummary>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<HeadcountPlanSummary>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<HeadcountPlanSummary> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.effectiveVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new HeadcountPlanSummaryReport(title, totals, counts, clock.now());
    }
}
