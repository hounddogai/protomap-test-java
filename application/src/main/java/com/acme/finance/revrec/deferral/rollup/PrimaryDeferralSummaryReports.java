package com.acme.finance.revrec.deferral.rollup;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class PrimaryDeferralSummaryReports {
    private PrimaryDeferralSummaryReports() {}

    public static PrimaryDeferralSummaryReport buildPrimaryDeferralSummaryReport(String title, List<PrimaryDeferralSummary> items, Clock clock) {
        Map<String, List<PrimaryDeferralSummary>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<PrimaryDeferralSummary>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<PrimaryDeferralSummary> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new PrimaryDeferralSummaryReport(title, totals, counts, clock.now());
    }
}
