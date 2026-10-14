package com.acme.finance.leasing.renewal.review;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class AdaptiveRenewalProfileReports {
    private AdaptiveRenewalProfileReports() {}

    public static AdaptiveRenewalProfileReport buildAdaptiveRenewalProfileReport(String title, List<AdaptiveRenewalProfile> items, Clock clock) {
        Map<String, List<AdaptiveRenewalProfile>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<AdaptiveRenewalProfile>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<AdaptiveRenewalProfile> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.projectedLoad()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new AdaptiveRenewalProfileReport(title, totals, counts, clock.now());
    }
}
