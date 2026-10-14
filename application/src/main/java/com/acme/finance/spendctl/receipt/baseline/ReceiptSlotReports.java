package com.acme.finance.spendctl.receipt.baseline;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class ReceiptSlotReports {
    private ReceiptSlotReports() {}

    public static ReceiptSlotReport buildReceiptSlotReport(String title, List<ReceiptSlot> items, Clock clock) {
        Map<String, List<ReceiptSlot>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<ReceiptSlot>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<ReceiptSlot> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new ReceiptSlotReport(title, totals, counts, clock.now());
    }
}
