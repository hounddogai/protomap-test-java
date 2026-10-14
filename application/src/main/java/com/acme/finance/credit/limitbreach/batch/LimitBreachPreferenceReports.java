package com.acme.finance.credit.limitbreach.batch;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class LimitBreachPreferenceReports {
    private LimitBreachPreferenceReports() {}

    public static LimitBreachPreferenceReport buildLimitBreachPreferenceReport(String title, List<LimitBreachPreference> items, Clock clock) {
        Map<String, List<LimitBreachPreference>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<LimitBreachPreference>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<LimitBreachPreference> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new LimitBreachPreferenceReport(title, totals, counts, clock.now());
    }
}
