package com.acme.finance.spendctl.purchasecard.cardmilestone;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class AdaptivePurchaseCardBundleReports {
    private AdaptivePurchaseCardBundleReports() {}

    public static AdaptivePurchaseCardBundleReport buildAdaptivePurchaseCardBundleReport(String title, List<AdaptivePurchaseCardBundle> items, Clock clock) {
        Map<String, List<AdaptivePurchaseCardBundle>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<AdaptivePurchaseCardBundle>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<AdaptivePurchaseCardBundle> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.effectiveValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new AdaptivePurchaseCardBundleReport(title, totals, counts, clock.now());
    }
}
