package com.acme.finance.leasing.paymentschedule.schedulerequest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class PendingPaymentScheduleRequestReports {
    private PendingPaymentScheduleRequestReports() {}

    public static PendingPaymentScheduleRequestReport buildPendingPaymentScheduleRequestReport(String title, List<PendingPaymentScheduleRequest> items, Clock clock) {
        Map<String, List<PendingPaymentScheduleRequest>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<PendingPaymentScheduleRequest>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<PendingPaymentScheduleRequest> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.measuredValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new PendingPaymentScheduleRequestReport(title, totals, counts, clock.now());
    }
}
