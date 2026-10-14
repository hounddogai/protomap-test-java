package com.acme.finance.regreport.template.policy;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class PendingTemplateDraftReports {
    private PendingTemplateDraftReports() {}

    public static PendingTemplateDraftReport buildPendingTemplateDraftReport(String title, List<PendingTemplateDraft> items, Clock clock) {
        Map<String, List<PendingTemplateDraft>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<PendingTemplateDraft>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<PendingTemplateDraft> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.measuredValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new PendingTemplateDraftReport(title, totals, counts, clock.now());
    }
}
