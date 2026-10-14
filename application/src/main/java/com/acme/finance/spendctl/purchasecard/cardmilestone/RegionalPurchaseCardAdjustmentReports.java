package com.acme.finance.spendctl.purchasecard.cardmilestone;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class RegionalPurchaseCardAdjustmentReports {
    private RegionalPurchaseCardAdjustmentReports() {}

    public static RegionalPurchaseCardAdjustmentReport buildRegionalPurchaseCardAdjustmentReport(String title, List<RegionalPurchaseCardAdjustment> items, Clock clock) {
        Map<String, List<RegionalPurchaseCardAdjustment>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<RegionalPurchaseCardAdjustment>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<RegionalPurchaseCardAdjustment> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.projectedVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new RegionalPurchaseCardAdjustmentReport(title, totals, counts, clock.now());
    }
}
