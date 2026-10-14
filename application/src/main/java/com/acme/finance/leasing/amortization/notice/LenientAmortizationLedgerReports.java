package com.acme.finance.leasing.amortization.notice;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class LenientAmortizationLedgerReports {
    private LenientAmortizationLedgerReports() {}

    public static LenientAmortizationLedgerReport buildLenientAmortizationLedgerReport(String title, List<LenientAmortizationLedger> items, Clock clock) {
        Map<String, List<LenientAmortizationLedger>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<LenientAmortizationLedger>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<LenientAmortizationLedger> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.effectiveValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new LenientAmortizationLedgerReport(title, totals, counts, clock.now());
    }
}
