package com.acme.finance.leasing.renewal.renewaldraft;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class RenewalPreferenceReports {
    private RenewalPreferenceReports() {}

    public static RenewalPreferenceReport buildRenewalPreferenceReport(String title, List<RenewalPreference> items, Clock clock) {
        Map<String, List<RenewalPreference>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<RenewalPreference>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<RenewalPreference> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new RenewalPreferenceReport(title, totals, counts, clock.now());
    }
}
