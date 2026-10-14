package com.acme.finance.fpna.headcountplan.planbundle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class LegacyHeadcountPlanQuotaReports {
    private LegacyHeadcountPlanQuotaReports() {}

    public static LegacyHeadcountPlanQuotaReport buildLegacyHeadcountPlanQuotaReport(String title, List<LegacyHeadcountPlanQuota> items, Clock clock) {
        Map<String, List<LegacyHeadcountPlanQuota>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<LegacyHeadcountPlanQuota>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<LegacyHeadcountPlanQuota> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.projectedTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new LegacyHeadcountPlanQuotaReport(title, totals, counts, clock.now());
    }
}
