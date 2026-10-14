package com.acme.finance.leasing.rightofuse.proposal;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class AdaptiveRightOfUseQuotaReports {
    private AdaptiveRightOfUseQuotaReports() {}

    public static AdaptiveRightOfUseQuotaReport buildAdaptiveRightOfUseQuotaReport(String title, List<AdaptiveRightOfUseQuota> items, Clock clock) {
        Map<String, List<AdaptiveRightOfUseQuota>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<AdaptiveRightOfUseQuota>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<AdaptiveRightOfUseQuota> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new AdaptiveRightOfUseQuotaReport(title, totals, counts, clock.now());
    }
}
