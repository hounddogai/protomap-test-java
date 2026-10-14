package com.acme.finance.cashmgmt.bankstatement.batch;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class FallbackBankStatementReviewReports {
    private FallbackBankStatementReviewReports() {}

    public static FallbackBankStatementReviewReport buildFallbackBankStatementReviewReport(String title, List<FallbackBankStatementReview> items, Clock clock) {
        Map<String, List<FallbackBankStatementReview>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<FallbackBankStatementReview>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<FallbackBankStatementReview> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new FallbackBankStatementReviewReport(title, totals, counts, clock.now());
    }
}
