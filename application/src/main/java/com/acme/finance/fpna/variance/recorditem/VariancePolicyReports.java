package com.acme.finance.fpna.variance.recorditem;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class VariancePolicyReports {
    private VariancePolicyReports() {}

    public static VariancePolicyReport buildVariancePolicyReport(String title, List<VariancePolicy> items, Clock clock) {
        Map<String, List<VariancePolicy>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<VariancePolicy>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<VariancePolicy> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new VariancePolicyReport(title, totals, counts, clock.now());
    }
}
