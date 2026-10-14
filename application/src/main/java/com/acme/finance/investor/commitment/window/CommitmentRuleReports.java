package com.acme.finance.investor.commitment.window;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class CommitmentRuleReports {
    private CommitmentRuleReports() {}

    public static CommitmentRuleReport buildCommitmentRuleReport(String title, List<CommitmentRule> items, Clock clock) {
        Map<String, List<CommitmentRule>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<CommitmentRule>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<CommitmentRule> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new CommitmentRuleReport(title, totals, counts, clock.now());
    }
}
