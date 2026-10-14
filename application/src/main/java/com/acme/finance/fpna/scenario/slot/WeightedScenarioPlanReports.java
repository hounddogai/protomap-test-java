package com.acme.finance.fpna.scenario.slot;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class WeightedScenarioPlanReports {
    private WeightedScenarioPlanReports() {}

    public static WeightedScenarioPlanReport buildWeightedScenarioPlanReport(String title, List<WeightedScenarioPlan> items, Clock clock) {
        Map<String, List<WeightedScenarioPlan>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<WeightedScenarioPlan>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<WeightedScenarioPlan> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.projectedTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new WeightedScenarioPlanReport(title, totals, counts, clock.now());
    }
}
