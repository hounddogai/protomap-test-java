package com.acme.finance.leasing.paymentschedule.recorditem;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class PrimaryPaymentScheduleCheckpointReports {
    private PrimaryPaymentScheduleCheckpointReports() {}

    public static PrimaryPaymentScheduleCheckpointReport buildPrimaryPaymentScheduleCheckpointReport(String title, List<PrimaryPaymentScheduleCheckpoint> items, Clock clock) {
        Map<String, List<PrimaryPaymentScheduleCheckpoint>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<PrimaryPaymentScheduleCheckpoint>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<PrimaryPaymentScheduleCheckpoint> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new PrimaryPaymentScheduleCheckpointReport(title, totals, counts, clock.now());
    }
}
