package com.acme.finance.spendctl.spendlimit.milestone;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class GlobalSpendLimitDigestReports {
    private GlobalSpendLimitDigestReports() {}

    public static GlobalSpendLimitDigestReport buildGlobalSpendLimitDigestReport(String title, List<GlobalSpendLimitDigest> items, Clock clock) {
        Map<String, List<GlobalSpendLimitDigest>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<GlobalSpendLimitDigest>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<GlobalSpendLimitDigest> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.effectiveValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new GlobalSpendLimitDigestReport(title, totals, counts, clock.now());
    }
}
