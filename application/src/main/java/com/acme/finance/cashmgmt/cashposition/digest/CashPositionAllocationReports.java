package com.acme.finance.cashmgmt.cashposition.digest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class CashPositionAllocationReports {
    private CashPositionAllocationReports() {}

    public static CashPositionAllocationReport buildCashPositionAllocationReport(String title, List<CashPositionAllocation> items, Clock clock) {
        Map<String, List<CashPositionAllocation>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<CashPositionAllocation>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<CashPositionAllocation> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.measuredValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new CashPositionAllocationReport(title, totals, counts, clock.now());
    }
}
