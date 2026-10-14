package com.acme.finance.fpna.scenario.scenariotemplate;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class RollingScenarioCycleReports {
    private RollingScenarioCycleReports() {}

    public static RollingScenarioCycleReport buildRollingScenarioCycleReport(String title, List<RollingScenarioCycle> items, Clock clock) {
        Map<String, List<RollingScenarioCycle>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<RollingScenarioCycle>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<RollingScenarioCycle> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new RollingScenarioCycleReport(title, totals, counts, clock.now());
    }
}
