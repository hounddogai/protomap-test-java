package com.acme.finance.taxops.taxreturn.returngroup;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class RollingTaxReturnGroupReports {
    private RollingTaxReturnGroupReports() {}

    public static RollingTaxReturnGroupReport buildRollingTaxReturnGroupReport(String title, List<RollingTaxReturnGroup> items, Clock clock) {
        Map<String, List<RollingTaxReturnGroup>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<RollingTaxReturnGroup>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<RollingTaxReturnGroup> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netLoad()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new RollingTaxReturnGroupReport(title, totals, counts, clock.now());
    }
}
