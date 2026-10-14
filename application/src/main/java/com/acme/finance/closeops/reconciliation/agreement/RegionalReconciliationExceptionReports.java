package com.acme.finance.closeops.reconciliation.agreement;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class RegionalReconciliationExceptionReports {
    private RegionalReconciliationExceptionReports() {}

    public static RegionalReconciliationExceptionReport buildRegionalReconciliationExceptionReport(String title, List<RegionalReconciliationException> items, Clock clock) {
        Map<String, List<RegionalReconciliationException>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<RegionalReconciliationException>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<RegionalReconciliationException> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new RegionalReconciliationExceptionReport(title, totals, counts, clock.now());
    }
}
