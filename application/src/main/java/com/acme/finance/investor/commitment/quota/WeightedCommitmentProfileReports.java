package com.acme.finance.investor.commitment.quota;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class WeightedCommitmentProfileReports {
    private WeightedCommitmentProfileReports() {}

    public static WeightedCommitmentProfileReport buildWeightedCommitmentProfileReport(String title, List<WeightedCommitmentProfile> items, Clock clock) {
        Map<String, List<WeightedCommitmentProfile>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<WeightedCommitmentProfile>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<WeightedCommitmentProfile> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedLoad()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new WeightedCommitmentProfileReport(title, totals, counts, clock.now());
    }
}
