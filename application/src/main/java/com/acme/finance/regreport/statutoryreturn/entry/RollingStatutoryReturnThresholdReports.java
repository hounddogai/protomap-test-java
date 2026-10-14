package com.acme.finance.regreport.statutoryreturn.entry;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class RollingStatutoryReturnThresholdReports {
    private RollingStatutoryReturnThresholdReports() {}

    public static RollingStatutoryReturnThresholdReport buildRollingStatutoryReturnThresholdReport(String title, List<RollingStatutoryReturnThreshold> items, Clock clock) {
        Map<String, List<RollingStatutoryReturnThreshold>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<RollingStatutoryReturnThreshold>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<RollingStatutoryReturnThreshold> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.projectedValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new RollingStatutoryReturnThresholdReport(title, totals, counts, clock.now());
    }
}
