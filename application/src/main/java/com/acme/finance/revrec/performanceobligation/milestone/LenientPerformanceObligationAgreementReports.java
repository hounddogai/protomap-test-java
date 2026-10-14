package com.acme.finance.revrec.performanceobligation.milestone;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class LenientPerformanceObligationAgreementReports {
    private LenientPerformanceObligationAgreementReports() {}

    public static LenientPerformanceObligationAgreementReport buildLenientPerformanceObligationAgreementReport(String title, List<LenientPerformanceObligationAgreement> items, Clock clock) {
        Map<String, List<LenientPerformanceObligationAgreement>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<LenientPerformanceObligationAgreement>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<LenientPerformanceObligationAgreement> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new LenientPerformanceObligationAgreementReport(title, totals, counts, clock.now());
    }
}
