package com.acme.finance.spendctl.purchasecard.score;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class PurchaseCardScoreReports {
    private PurchaseCardScoreReports() {}

    public static PurchaseCardScoreReport buildPurchaseCardScoreReport(String title, List<PurchaseCardScore> items, Clock clock) {
        Map<String, List<PurchaseCardScore>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<PurchaseCardScore>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<PurchaseCardScore> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new PurchaseCardScoreReport(title, totals, counts, clock.now());
    }
}
