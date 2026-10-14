package com.acme.finance.credit.limitbreach.preference;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class LenientLimitBreachPreferenceReports {
    private LenientLimitBreachPreferenceReports() {}

    public static LenientLimitBreachPreferenceReport buildLenientLimitBreachPreferenceReport(String title, List<LenientLimitBreachPreference> items, Clock clock) {
        Map<String, List<LenientLimitBreachPreference>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<LenientLimitBreachPreference>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<LenientLimitBreachPreference> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.effectiveExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new LenientLimitBreachPreferenceReport(title, totals, counts, clock.now());
    }
}
