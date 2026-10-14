package com.acme.finance.spendctl.policybreach.breachwindow;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class StrictPolicyBreachWindowReports {
    private StrictPolicyBreachWindowReports() {}

    public static StrictPolicyBreachWindowReport buildStrictPolicyBreachWindowReport(String title, List<StrictPolicyBreachWindow> items, Clock clock) {
        Map<String, List<StrictPolicyBreachWindow>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<StrictPolicyBreachWindow>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<StrictPolicyBreachWindow> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new StrictPolicyBreachWindowReport(title, totals, counts, clock.now());
    }
}
