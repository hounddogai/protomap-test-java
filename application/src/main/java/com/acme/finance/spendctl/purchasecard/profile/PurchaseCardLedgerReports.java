package com.acme.finance.spendctl.purchasecard.profile;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class PurchaseCardLedgerReports {
    private PurchaseCardLedgerReports() {}

    public static PurchaseCardLedgerReport buildPurchaseCardLedgerReport(String title, List<PurchaseCardLedger> items, Clock clock) {
        Map<String, List<PurchaseCardLedger>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<PurchaseCardLedger>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<PurchaseCardLedger> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.measuredValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new PurchaseCardLedgerReport(title, totals, counts, clock.now());
    }
}
