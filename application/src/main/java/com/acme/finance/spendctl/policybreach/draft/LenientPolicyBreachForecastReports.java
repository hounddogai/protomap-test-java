package com.acme.finance.spendctl.policybreach.draft;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class LenientPolicyBreachForecastReports {
    private LenientPolicyBreachForecastReports() {}

    public static LenientPolicyBreachForecastReport buildLenientPolicyBreachForecastReport(String title, List<LenientPolicyBreachForecast> items, Clock clock) {
        Map<String, List<LenientPolicyBreachForecast>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<LenientPolicyBreachForecast>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<LenientPolicyBreachForecast> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new LenientPolicyBreachForecastReport(title, totals, counts, clock.now());
    }
}
