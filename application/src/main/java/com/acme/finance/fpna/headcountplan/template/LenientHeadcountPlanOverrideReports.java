package com.acme.finance.fpna.headcountplan.template;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class LenientHeadcountPlanOverrideReports {
    private LenientHeadcountPlanOverrideReports() {}

    public static LenientHeadcountPlanOverrideReport buildLenientHeadcountPlanOverrideReport(String title, List<LenientHeadcountPlanOverride> items, Clock clock) {
        Map<String, List<LenientHeadcountPlanOverride>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<LenientHeadcountPlanOverride>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<LenientHeadcountPlanOverride> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.measuredValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new LenientHeadcountPlanOverrideReport(title, totals, counts, clock.now());
    }
}
