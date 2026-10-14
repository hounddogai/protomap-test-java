package com.acme.finance.cashmgmt.pool.budget;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class TieredPoolAgreementReports {
    private TieredPoolAgreementReports() {}

    public static TieredPoolAgreementReport buildTieredPoolAgreementReport(String title, List<TieredPoolAgreement> items, Clock clock) {
        Map<String, List<TieredPoolAgreement>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<TieredPoolAgreement>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<TieredPoolAgreement> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new TieredPoolAgreementReport(title, totals, counts, clock.now());
    }
}
