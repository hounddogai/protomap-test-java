package com.acme.finance.leasing.paymentschedule.agreement;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class DefaultPaymentScheduleBudgetReports {
    private DefaultPaymentScheduleBudgetReports() {}

    public static DefaultPaymentScheduleBudgetReport buildDefaultPaymentScheduleBudgetReport(String title, List<DefaultPaymentScheduleBudget> items, Clock clock) {
        Map<String, List<DefaultPaymentScheduleBudget>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<DefaultPaymentScheduleBudget>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<DefaultPaymentScheduleBudget> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new DefaultPaymentScheduleBudgetReport(title, totals, counts, clock.now());
    }
}
