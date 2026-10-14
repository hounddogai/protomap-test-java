package com.acme.finance.credit.creditline.bundle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class CreditLineBundleReports {
    private CreditLineBundleReports() {}

    public static CreditLineBundleReport buildCreditLineBundleReport(String title, List<CreditLineBundle> items, Clock clock) {
        Map<String, List<CreditLineBundle>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<CreditLineBundle>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<CreditLineBundle> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netLoad()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new CreditLineBundleReport(title, totals, counts, clock.now());
    }
}
