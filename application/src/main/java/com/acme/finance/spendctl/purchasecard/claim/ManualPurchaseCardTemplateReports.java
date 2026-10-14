package com.acme.finance.spendctl.purchasecard.claim;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class ManualPurchaseCardTemplateReports {
    private ManualPurchaseCardTemplateReports() {}

    public static ManualPurchaseCardTemplateReport buildManualPurchaseCardTemplateReport(String title, List<ManualPurchaseCardTemplate> items, Clock clock) {
        Map<String, List<ManualPurchaseCardTemplate>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<ManualPurchaseCardTemplate>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<ManualPurchaseCardTemplate> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new ManualPurchaseCardTemplateReport(title, totals, counts, clock.now());
    }
}
