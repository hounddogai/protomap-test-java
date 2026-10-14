package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class ReconciliationReviewReports {
    private ReconciliationReviewReports() {}

    public static ReconciliationReviewReport buildReconciliationReviewReport(String title, List<ReconciliationReview> items, Clock clock) {
        Map<String, List<ReconciliationReview>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<ReconciliationReview>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<ReconciliationReview> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.measuredValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new ReconciliationReviewReport(title, totals, counts, clock.now());
    }
}
