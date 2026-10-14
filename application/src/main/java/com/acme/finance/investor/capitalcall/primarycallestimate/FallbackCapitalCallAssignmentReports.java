package com.acme.finance.investor.capitalcall.primarycallestimate;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class FallbackCapitalCallAssignmentReports {
    private FallbackCapitalCallAssignmentReports() {}

    public static FallbackCapitalCallAssignmentReport buildFallbackCapitalCallAssignmentReport(String title, List<FallbackCapitalCallAssignment> items, Clock clock) {
        Map<String, List<FallbackCapitalCallAssignment>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<FallbackCapitalCallAssignment>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<FallbackCapitalCallAssignment> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new FallbackCapitalCallAssignmentReport(title, totals, counts, clock.now());
    }
}
