package com.acme.finance.regreport.statutoryreturn.threshold;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class StatutoryReturnThresholdReports {
    private StatutoryReturnThresholdReports() {}

    public static StatutoryReturnThresholdReport buildStatutoryReturnThresholdReport(String title, List<StatutoryReturnThreshold> items, Clock clock) {
        Map<String, List<StatutoryReturnThreshold>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<StatutoryReturnThreshold>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<StatutoryReturnThreshold> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netLoad()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new StatutoryReturnThresholdReport(title, totals, counts, clock.now());
    }
}
