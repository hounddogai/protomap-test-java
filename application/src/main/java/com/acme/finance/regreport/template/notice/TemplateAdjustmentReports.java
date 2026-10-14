package com.acme.finance.regreport.template.notice;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class TemplateAdjustmentReports {
    private TemplateAdjustmentReports() {}

    public static TemplateAdjustmentReport buildTemplateAdjustmentReport(String title, List<TemplateAdjustment> items, Clock clock) {
        Map<String, List<TemplateAdjustment>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<TemplateAdjustment>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<TemplateAdjustment> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new TemplateAdjustmentReport(title, totals, counts, clock.now());
    }
}
