package com.acme.finance.fpna.planversion.preference;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class StrictPlanVersionThresholdReports {
    private StrictPlanVersionThresholdReports() {}

    public static StrictPlanVersionThresholdReport buildStrictPlanVersionThresholdReport(String title, List<StrictPlanVersionThreshold> items, Clock clock) {
        Map<String, List<StrictPlanVersionThreshold>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<StrictPlanVersionThreshold>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<StrictPlanVersionThreshold> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.measuredValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new StrictPlanVersionThresholdReport(title, totals, counts, clock.now());
    }
}
