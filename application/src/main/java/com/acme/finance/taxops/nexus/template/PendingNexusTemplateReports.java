package com.acme.finance.taxops.nexus.template;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class PendingNexusTemplateReports {
    private PendingNexusTemplateReports() {}

    public static PendingNexusTemplateReport buildPendingNexusTemplateReport(String title, List<PendingNexusTemplate> items, Clock clock) {
        Map<String, List<PendingNexusTemplate>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<PendingNexusTemplate>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<PendingNexusTemplate> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new PendingNexusTemplateReport(title, totals, counts, clock.now());
    }
}
