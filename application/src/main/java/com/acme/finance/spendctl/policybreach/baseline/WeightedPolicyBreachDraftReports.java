package com.acme.finance.spendctl.policybreach.baseline;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class WeightedPolicyBreachDraftReports {
    private WeightedPolicyBreachDraftReports() {}

    public static WeightedPolicyBreachDraftReport buildWeightedPolicyBreachDraftReport(String title, List<WeightedPolicyBreachDraft> items, Clock clock) {
        Map<String, List<WeightedPolicyBreachDraft>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<WeightedPolicyBreachDraft>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<WeightedPolicyBreachDraft> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.projectedTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new WeightedPolicyBreachDraftReport(title, totals, counts, clock.now());
    }
}
