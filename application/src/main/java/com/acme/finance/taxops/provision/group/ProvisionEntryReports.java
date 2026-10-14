package com.acme.finance.taxops.provision.group;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class ProvisionEntryReports {
    private ProvisionEntryReports() {}

    public static ProvisionEntryReport buildProvisionEntryReport(String title, List<ProvisionEntry> items, Clock clock) {
        Map<String, List<ProvisionEntry>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<ProvisionEntry>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<ProvisionEntry> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.measuredValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new ProvisionEntryReport(title, totals, counts, clock.now());
    }
}
