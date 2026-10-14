package com.acme.finance.spendctl.receipt.receiptscore;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class FallbackReceiptBudgetReports {
    private FallbackReceiptBudgetReports() {}

    public static FallbackReceiptBudgetReport buildFallbackReceiptBudgetReport(String title, List<FallbackReceiptBudget> items, Clock clock) {
        Map<String, List<FallbackReceiptBudget>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<FallbackReceiptBudget>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<FallbackReceiptBudget> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new FallbackReceiptBudgetReport(title, totals, counts, clock.now());
    }
}
