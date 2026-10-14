package com.acme.finance.closeops.elimination.preference;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class EliminationPreferenceReports {
    private EliminationPreferenceReports() {}

    public static EliminationPreferenceReport buildEliminationPreferenceReport(String title, List<EliminationPreference> items, Clock clock) {
        Map<String, List<EliminationPreference>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<EliminationPreference>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<EliminationPreference> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedLoad()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new EliminationPreferenceReport(title, totals, counts, clock.now());
    }
}
