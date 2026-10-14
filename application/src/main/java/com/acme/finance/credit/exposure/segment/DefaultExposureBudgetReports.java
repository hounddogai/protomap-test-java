package com.acme.finance.credit.exposure.segment;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class DefaultExposureBudgetReports {
    private DefaultExposureBudgetReports() {}

    public static DefaultExposureBudgetReport buildDefaultExposureBudgetReport(String title, List<DefaultExposureBudget> items, Clock clock) {
        Map<String, List<DefaultExposureBudget>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<DefaultExposureBudget>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<DefaultExposureBudget> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new DefaultExposureBudgetReport(title, totals, counts, clock.now());
    }
}
