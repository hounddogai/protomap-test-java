package com.acme.finance.leasing.paymentschedule.allocation;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class AdaptivePaymentScheduleScoreReports {
    private AdaptivePaymentScheduleScoreReports() {}

    public static AdaptivePaymentScheduleScoreReport buildAdaptivePaymentScheduleScoreReport(String title, List<AdaptivePaymentScheduleScore> items, Clock clock) {
        Map<String, List<AdaptivePaymentScheduleScore>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<AdaptivePaymentScheduleScore>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<AdaptivePaymentScheduleScore> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new AdaptivePaymentScheduleScoreReport(title, totals, counts, clock.now());
    }
}
