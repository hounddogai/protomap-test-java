package com.acme.finance.spendctl.purchasecard.tier;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class PurchaseCardCycleReports {
    private PurchaseCardCycleReports() {}

    public static PurchaseCardCycleReport buildPurchaseCardCycleReport(String title, List<PurchaseCardCycle> items, Clock clock) {
        Map<String, List<PurchaseCardCycle>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<PurchaseCardCycle>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<PurchaseCardCycle> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new PurchaseCardCycleReport(title, totals, counts, clock.now());
    }
}
