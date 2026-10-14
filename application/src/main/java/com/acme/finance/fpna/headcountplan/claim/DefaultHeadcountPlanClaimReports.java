package com.acme.finance.fpna.headcountplan.claim;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class DefaultHeadcountPlanClaimReports {
    private DefaultHeadcountPlanClaimReports() {}

    public static DefaultHeadcountPlanClaimReport buildDefaultHeadcountPlanClaimReport(String title, List<DefaultHeadcountPlanClaim> items, Clock clock) {
        Map<String, List<DefaultHeadcountPlanClaim>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<DefaultHeadcountPlanClaim>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<DefaultHeadcountPlanClaim> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.effectiveValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new DefaultHeadcountPlanClaimReport(title, totals, counts, clock.now());
    }
}
