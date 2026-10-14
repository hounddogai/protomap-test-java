package com.acme.finance.leasing.paymentschedule.request;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class PaymentScheduleManifestReports {
    private PaymentScheduleManifestReports() {}

    public static PaymentScheduleManifestReport buildPaymentScheduleManifestReport(String title, List<PaymentScheduleManifest> items, Clock clock) {
        Map<String, List<PaymentScheduleManifest>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<PaymentScheduleManifest>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<PaymentScheduleManifest> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new PaymentScheduleManifestReport(title, totals, counts, clock.now());
    }
}
