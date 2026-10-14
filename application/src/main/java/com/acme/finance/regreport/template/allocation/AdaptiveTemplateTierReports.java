package com.acme.finance.regreport.template.allocation;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class AdaptiveTemplateTierReports {
    private AdaptiveTemplateTierReports() {}

    public static AdaptiveTemplateTierReport buildAdaptiveTemplateTierReport(String title, List<AdaptiveTemplateTier> items, Clock clock) {
        Map<String, List<AdaptiveTemplateTier>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<AdaptiveTemplateTier>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<AdaptiveTemplateTier> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new AdaptiveTemplateTierReport(title, totals, counts, clock.now());
    }
}
