package com.acme.finance.cashmgmt.cashposition.exception;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class CashPositionClaimReports {
    private CashPositionClaimReports() {}

    public static CashPositionClaimReport buildCashPositionClaimReport(String title, List<CashPositionClaim> items, Clock clock) {
        Map<String, List<CashPositionClaim>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<CashPositionClaim>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<CashPositionClaim> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedLoad()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new CashPositionClaimReport(title, totals, counts, clock.now());
    }
}
