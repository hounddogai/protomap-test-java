package com.acme.finance.leasing.paymentschedule.draft;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class RollingPaymentScheduleOverrideReports {
    private RollingPaymentScheduleOverrideReports() {}

    public static RollingPaymentScheduleOverrideReport buildRollingPaymentScheduleOverrideReport(String title, List<RollingPaymentScheduleOverride> items, Clock clock) {
        Map<String, List<RollingPaymentScheduleOverride>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<RollingPaymentScheduleOverride>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<RollingPaymentScheduleOverride> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.projectedVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new RollingPaymentScheduleOverrideReport(title, totals, counts, clock.now());
    }
}
