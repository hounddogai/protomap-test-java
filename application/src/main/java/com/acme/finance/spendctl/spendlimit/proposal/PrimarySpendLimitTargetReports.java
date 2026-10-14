package com.acme.finance.spendctl.spendlimit.proposal;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class PrimarySpendLimitTargetReports {
    private PrimarySpendLimitTargetReports() {}

    public static PrimarySpendLimitTargetReport buildPrimarySpendLimitTargetReport(String title, List<PrimarySpendLimitTarget> items, Clock clock) {
        Map<String, List<PrimarySpendLimitTarget>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<PrimarySpendLimitTarget>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<PrimarySpendLimitTarget> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new PrimarySpendLimitTargetReport(title, totals, counts, clock.now());
    }
}
