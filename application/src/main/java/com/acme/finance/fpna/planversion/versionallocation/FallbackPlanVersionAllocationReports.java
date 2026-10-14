package com.acme.finance.fpna.planversion.versionallocation;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class FallbackPlanVersionAllocationReports {
    private FallbackPlanVersionAllocationReports() {}

    public static FallbackPlanVersionAllocationReport buildFallbackPlanVersionAllocationReport(String title, List<FallbackPlanVersionAllocation> items, Clock clock) {
        Map<String, List<FallbackPlanVersionAllocation>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<FallbackPlanVersionAllocation>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<FallbackPlanVersionAllocation> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new FallbackPlanVersionAllocationReport(title, totals, counts, clock.now());
    }
}
