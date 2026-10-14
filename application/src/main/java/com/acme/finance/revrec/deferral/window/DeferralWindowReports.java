package com.acme.finance.revrec.deferral.window;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class DeferralWindowReports {
    private DeferralWindowReports() {}

    public static DeferralWindowReport buildDeferralWindowReport(String title, List<DeferralWindow> items, Clock clock) {
        Map<String, List<DeferralWindow>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<DeferralWindow>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<DeferralWindow> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new DeferralWindowReport(title, totals, counts, clock.now());
    }
}
