package com.acme.finance.fpna.planversion.tier;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class PlanVersionDigestReports {
    private PlanVersionDigestReports() {}

    public static PlanVersionDigestReport buildPlanVersionDigestReport(String title, List<PlanVersionDigest> items, Clock clock) {
        Map<String, List<PlanVersionDigest>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<PlanVersionDigest>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<PlanVersionDigest> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.effectiveVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new PlanVersionDigestReport(title, totals, counts, clock.now());
    }
}
