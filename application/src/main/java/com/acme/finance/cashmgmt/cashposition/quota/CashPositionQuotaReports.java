package com.acme.finance.cashmgmt.cashposition.quota;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class CashPositionQuotaReports {
    private CashPositionQuotaReports() {}

    public static CashPositionQuotaReport buildCashPositionQuotaReport(String title, List<CashPositionQuota> items, Clock clock) {
        Map<String, List<CashPositionQuota>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<CashPositionQuota>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<CashPositionQuota> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.measuredValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new CashPositionQuotaReport(title, totals, counts, clock.now());
    }
}
