package com.acme.finance.revrec.billing.template;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class BillingTemplateReports {
    private BillingTemplateReports() {}

    public static BillingTemplateReport buildBillingTemplateReport(String title, List<BillingTemplate> items, Clock clock) {
        Map<String, List<BillingTemplate>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<BillingTemplate>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<BillingTemplate> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.measuredValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new BillingTemplateReport(title, totals, counts, clock.now());
    }
}
