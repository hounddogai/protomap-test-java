package com.acme.finance.taxops.withholding.milestone;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class RegionalWithholdingRuleReports {
    private RegionalWithholdingRuleReports() {}

    public static RegionalWithholdingRuleReport buildRegionalWithholdingRuleReport(String title, List<RegionalWithholdingRule> items, Clock clock) {
        Map<String, List<RegionalWithholdingRule>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<RegionalWithholdingRule>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<RegionalWithholdingRule> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.projectedExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new RegionalWithholdingRuleReport(title, totals, counts, clock.now());
    }
}
