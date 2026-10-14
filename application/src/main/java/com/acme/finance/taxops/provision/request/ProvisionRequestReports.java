package com.acme.finance.taxops.provision.request;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class ProvisionRequestReports {
    private ProvisionRequestReports() {}

    public static ProvisionRequestReport buildProvisionRequestReport(String title, List<ProvisionRequest> items, Clock clock) {
        Map<String, List<ProvisionRequest>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<ProvisionRequest>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<ProvisionRequest> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new ProvisionRequestReport(title, totals, counts, clock.now());
    }
}
