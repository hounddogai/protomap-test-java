package com.acme.finance.credit.creditline.group;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class CreditLineGroupReports {
    private CreditLineGroupReports() {}

    public static CreditLineGroupReport buildCreditLineGroupReport(String title, List<CreditLineGroup> items, Clock clock) {
        Map<String, List<CreditLineGroup>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<CreditLineGroup>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<CreditLineGroup> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new CreditLineGroupReport(title, totals, counts, clock.now());
    }
}
