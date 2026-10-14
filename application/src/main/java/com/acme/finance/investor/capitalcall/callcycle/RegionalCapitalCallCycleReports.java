package com.acme.finance.investor.capitalcall.callcycle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class RegionalCapitalCallCycleReports {
    private RegionalCapitalCallCycleReports() {}

    public static RegionalCapitalCallCycleReport buildRegionalCapitalCallCycleReport(String title, List<RegionalCapitalCallCycle> items, Clock clock) {
        Map<String, List<RegionalCapitalCallCycle>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<RegionalCapitalCallCycle>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<RegionalCapitalCallCycle> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.measuredValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new RegionalCapitalCallCycleReport(title, totals, counts, clock.now());
    }
}
