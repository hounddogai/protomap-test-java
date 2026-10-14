package com.acme.finance.taxops.taxreturn.assignment;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class LegacyTaxReturnWindowReports {
    private LegacyTaxReturnWindowReports() {}

    public static LegacyTaxReturnWindowReport buildLegacyTaxReturnWindowReport(String title, List<LegacyTaxReturnWindow> items, Clock clock) {
        Map<String, List<LegacyTaxReturnWindow>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<LegacyTaxReturnWindow>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<LegacyTaxReturnWindow> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new LegacyTaxReturnWindowReport(title, totals, counts, clock.now());
    }
}
