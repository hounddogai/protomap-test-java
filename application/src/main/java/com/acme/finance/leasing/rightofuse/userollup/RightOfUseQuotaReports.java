package com.acme.finance.leasing.rightofuse.userollup;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class RightOfUseQuotaReports {
    private RightOfUseQuotaReports() {}

    public static RightOfUseQuotaReport buildRightOfUseQuotaReport(String title, List<RightOfUseQuota> items, Clock clock) {
        Map<String, List<RightOfUseQuota>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<RightOfUseQuota>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<RightOfUseQuota> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new RightOfUseQuotaReport(title, totals, counts, clock.now());
    }
}
