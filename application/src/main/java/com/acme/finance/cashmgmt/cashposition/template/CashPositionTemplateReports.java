package com.acme.finance.cashmgmt.cashposition.template;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class CashPositionTemplateReports {
    private CashPositionTemplateReports() {}

    public static CashPositionTemplateReport buildCashPositionTemplateReport(String title, List<CashPositionTemplate> items, Clock clock) {
        Map<String, List<CashPositionTemplate>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<CashPositionTemplate>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<CashPositionTemplate> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.measuredValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new CashPositionTemplateReport(title, totals, counts, clock.now());
    }
}
