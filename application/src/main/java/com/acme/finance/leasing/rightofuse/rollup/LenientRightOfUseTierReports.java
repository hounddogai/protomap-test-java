package com.acme.finance.leasing.rightofuse.rollup;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class LenientRightOfUseTierReports {
    private LenientRightOfUseTierReports() {}

    public static LenientRightOfUseTierReport buildLenientRightOfUseTierReport(String title, List<LenientRightOfUseTier> items, Clock clock) {
        Map<String, List<LenientRightOfUseTier>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<LenientRightOfUseTier>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<LenientRightOfUseTier> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedLoad()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new LenientRightOfUseTierReport(title, totals, counts, clock.now());
    }
}
