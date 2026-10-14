package com.acme.finance.taxops.provision.group;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class ProvisionGroupReports {
    private ProvisionGroupReports() {}

    public static ProvisionGroupReport buildProvisionGroupReport(String title, List<ProvisionGroup> items, Clock clock) {
        Map<String, List<ProvisionGroup>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<ProvisionGroup>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<ProvisionGroup> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.effectiveTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new ProvisionGroupReport(title, totals, counts, clock.now());
    }
}
