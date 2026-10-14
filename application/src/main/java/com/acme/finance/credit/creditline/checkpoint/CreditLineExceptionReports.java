package com.acme.finance.credit.creditline.checkpoint;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class CreditLineExceptionReports {
    private CreditLineExceptionReports() {}

    public static CreditLineExceptionReport buildCreditLineExceptionReport(String title, List<CreditLineException> items, Clock clock) {
        Map<String, List<CreditLineException>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<CreditLineException>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<CreditLineException> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new CreditLineExceptionReport(title, totals, counts, clock.now());
    }
}
