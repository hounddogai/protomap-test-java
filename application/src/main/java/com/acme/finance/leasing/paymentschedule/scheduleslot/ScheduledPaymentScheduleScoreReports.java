package com.acme.finance.leasing.paymentschedule.scheduleslot;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class ScheduledPaymentScheduleScoreReports {
    private ScheduledPaymentScheduleScoreReports() {}

    public static ScheduledPaymentScheduleScoreReport buildScheduledPaymentScheduleScoreReport(String title, List<ScheduledPaymentScheduleScore> items, Clock clock) {
        Map<String, List<ScheduledPaymentScheduleScore>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<ScheduledPaymentScheduleScore>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<ScheduledPaymentScheduleScore> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.effectiveTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new ScheduledPaymentScheduleScoreReport(title, totals, counts, clock.now());
    }
}
