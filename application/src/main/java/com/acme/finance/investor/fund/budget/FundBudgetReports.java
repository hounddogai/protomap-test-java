package com.acme.finance.investor.fund.budget;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class FundBudgetReports {
    private FundBudgetReports() {}

    public static FundBudgetReport buildFundBudgetReport(String title, List<FundBudget> items, Clock clock) {
        Map<String, List<FundBudget>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<FundBudget>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<FundBudget> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new FundBudgetReport(title, totals, counts, clock.now());
    }
}
