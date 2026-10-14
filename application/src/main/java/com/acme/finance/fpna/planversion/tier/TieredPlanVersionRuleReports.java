package com.acme.finance.fpna.planversion.tier;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class TieredPlanVersionRuleReports {
    private TieredPlanVersionRuleReports() {}

    public static TieredPlanVersionRuleReport buildTieredPlanVersionRuleReport(String title, List<TieredPlanVersionRule> items, Clock clock) {
        Map<String, List<TieredPlanVersionRule>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<TieredPlanVersionRule>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<TieredPlanVersionRule> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new TieredPlanVersionRuleReport(title, totals, counts, clock.now());
    }
}
