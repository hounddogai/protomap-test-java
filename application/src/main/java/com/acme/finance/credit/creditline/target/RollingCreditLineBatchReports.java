package com.acme.finance.credit.creditline.target;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class RollingCreditLineBatchReports {
    private RollingCreditLineBatchReports() {}

    public static RollingCreditLineBatchReport buildRollingCreditLineBatchReport(String title, List<RollingCreditLineBatch> items, Clock clock) {
        Map<String, List<RollingCreditLineBatch>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<RollingCreditLineBatch>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<RollingCreditLineBatch> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new RollingCreditLineBatchReport(title, totals, counts, clock.now());
    }
}
