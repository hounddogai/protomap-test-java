package com.acme.finance.closeops.accrual.quota;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class PendingAccrualQuotaReports {
    private PendingAccrualQuotaReports() {}

    public static PendingAccrualQuotaReport buildPendingAccrualQuotaReport(String title, List<PendingAccrualQuota> items, Clock clock) {
        Map<String, List<PendingAccrualQuota>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<PendingAccrualQuota>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<PendingAccrualQuota> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new PendingAccrualQuotaReport(title, totals, counts, clock.now());
    }
}
