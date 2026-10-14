package com.acme.finance.fpna.planversion.versionthreshold;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class PlanVersionScheduleReports {
    private PlanVersionScheduleReports() {}

    public static PlanVersionScheduleReport buildPlanVersionScheduleReport(String title, List<PlanVersionSchedule> items, Clock clock) {
        Map<String, List<PlanVersionSchedule>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<PlanVersionSchedule>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<PlanVersionSchedule> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new PlanVersionScheduleReport(title, totals, counts, clock.now());
    }
}
