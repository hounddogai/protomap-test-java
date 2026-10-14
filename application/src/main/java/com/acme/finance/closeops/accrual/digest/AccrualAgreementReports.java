package com.acme.finance.closeops.accrual.digest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class AccrualAgreementReports {
    private AccrualAgreementReports() {}

    public static AccrualAgreementReport buildAccrualAgreementReport(String title, List<AccrualAgreement> items, Clock clock) {
        Map<String, List<AccrualAgreement>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<AccrualAgreement>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<AccrualAgreement> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new AccrualAgreementReport(title, totals, counts, clock.now());
    }
}
