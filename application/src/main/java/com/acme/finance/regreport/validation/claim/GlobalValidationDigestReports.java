package com.acme.finance.regreport.validation.claim;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class GlobalValidationDigestReports {
    private GlobalValidationDigestReports() {}

    public static GlobalValidationDigestReport buildGlobalValidationDigestReport(String title, List<GlobalValidationDigest> items, Clock clock) {
        Map<String, List<GlobalValidationDigest>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<GlobalValidationDigest>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<GlobalValidationDigest> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new GlobalValidationDigestReport(title, totals, counts, clock.now());
    }
}
