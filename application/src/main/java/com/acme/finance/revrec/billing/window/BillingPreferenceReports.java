package com.acme.finance.revrec.billing.window;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class BillingPreferenceReports {
    private BillingPreferenceReports() {}

    public static BillingPreferenceReport buildBillingPreferenceReport(String title, List<BillingPreference> items, Clock clock) {
        Map<String, List<BillingPreference>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<BillingPreference>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<BillingPreference> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.effectiveVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new BillingPreferenceReport(title, totals, counts, clock.now());
    }
}
