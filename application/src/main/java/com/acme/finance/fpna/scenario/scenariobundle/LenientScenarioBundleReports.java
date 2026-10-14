package com.acme.finance.fpna.scenario.scenariobundle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class LenientScenarioBundleReports {
    private LenientScenarioBundleReports() {}

    public static LenientScenarioBundleReport buildLenientScenarioBundleReport(String title, List<LenientScenarioBundle> items, Clock clock) {
        Map<String, List<LenientScenarioBundle>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<LenientScenarioBundle>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<LenientScenarioBundle> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new LenientScenarioBundleReport(title, totals, counts, clock.now());
    }
}
