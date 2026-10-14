package com.acme.finance.spendctl.purchasecard.cardscore;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class TieredPurchaseCardScoreReports {
    private TieredPurchaseCardScoreReports() {}

    public static TieredPurchaseCardScoreReport buildTieredPurchaseCardScoreReport(String title, List<TieredPurchaseCardScore> items, Clock clock) {
        Map<String, List<TieredPurchaseCardScore>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<TieredPurchaseCardScore>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<TieredPurchaseCardScore> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new TieredPurchaseCardScoreReport(title, totals, counts, clock.now());
    }
}
