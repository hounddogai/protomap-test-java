package com.acme.finance.closeops.accrual.digest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class ScheduledAccrualDigestReports {
    private ScheduledAccrualDigestReports() {}

    public static ScheduledAccrualDigestReport buildScheduledAccrualDigestReport(String title, List<ScheduledAccrualDigest> items, Clock clock) {
        Map<String, List<ScheduledAccrualDigest>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<ScheduledAccrualDigest>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<ScheduledAccrualDigest> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.projectedTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new ScheduledAccrualDigestReport(title, totals, counts, clock.now());
    }
}
