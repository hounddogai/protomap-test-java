package com.acme.finance.leasing.lease.recorditem;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class ManualLeaseQuotaReports {
    private ManualLeaseQuotaReports() {}

    public static ManualLeaseQuotaReport buildManualLeaseQuotaReport(String title, List<ManualLeaseQuota> items, Clock clock) {
        Map<String, List<ManualLeaseQuota>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<ManualLeaseQuota>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<ManualLeaseQuota> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new ManualLeaseQuotaReport(title, totals, counts, clock.now());
    }
}
