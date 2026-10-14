package com.acme.finance.revrec.billing.budget;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class RegionalBillingEstimateReports {
    private RegionalBillingEstimateReports() {}

    public static RegionalBillingEstimateReport buildRegionalBillingEstimateReport(String title, List<RegionalBillingEstimate> items, Clock clock) {
        Map<String, List<RegionalBillingEstimate>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<RegionalBillingEstimate>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<RegionalBillingEstimate> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new RegionalBillingEstimateReport(title, totals, counts, clock.now());
    }
}
