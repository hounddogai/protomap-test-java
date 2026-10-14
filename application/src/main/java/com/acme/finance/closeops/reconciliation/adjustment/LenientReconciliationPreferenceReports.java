package com.acme.finance.closeops.reconciliation.adjustment;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class LenientReconciliationPreferenceReports {
    private LenientReconciliationPreferenceReports() {}

    public static LenientReconciliationPreferenceReport buildLenientReconciliationPreferenceReport(String title, List<LenientReconciliationPreference> items, Clock clock) {
        Map<String, List<LenientReconciliationPreference>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<LenientReconciliationPreference>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<LenientReconciliationPreference> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.measuredValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new LenientReconciliationPreferenceReport(title, totals, counts, clock.now());
    }
}
