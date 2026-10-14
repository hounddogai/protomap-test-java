package com.acme.finance.credit.covenant.recorditem;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class CovenantBudgetReports {
    private CovenantBudgetReports() {}

    public static CovenantBudgetReport buildCovenantBudgetReport(String title, List<CovenantBudget> items, Clock clock) {
        Map<String, List<CovenantBudget>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<CovenantBudget>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<CovenantBudget> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new CovenantBudgetReport(title, totals, counts, clock.now());
    }
}
