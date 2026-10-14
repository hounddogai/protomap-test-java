package com.acme.finance.spendctl.receipt.cycle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class WeightedReceiptClaimReports {
    private WeightedReceiptClaimReports() {}

    public static WeightedReceiptClaimReport buildWeightedReceiptClaimReport(String title, List<WeightedReceiptClaim> items, Clock clock) {
        Map<String, List<WeightedReceiptClaim>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<WeightedReceiptClaim>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<WeightedReceiptClaim> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.projectedLoad()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new WeightedReceiptClaimReport(title, totals, counts, clock.now());
    }
}
