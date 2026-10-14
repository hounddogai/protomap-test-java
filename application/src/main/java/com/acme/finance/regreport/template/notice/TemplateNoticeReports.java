package com.acme.finance.regreport.template.notice;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class TemplateNoticeReports {
    private TemplateNoticeReports() {}

    public static TemplateNoticeReport buildTemplateNoticeReport(String title, List<TemplateNotice> items, Clock clock) {
        Map<String, List<TemplateNotice>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<TemplateNotice>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<TemplateNotice> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.effectiveExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new TemplateNoticeReport(title, totals, counts, clock.now());
    }
}
