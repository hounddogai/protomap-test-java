package com.acme.finance.investor.commitment.baseline;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class CommitmentBudgetReports {
    private CommitmentBudgetReports() {}

    public static CommitmentBudgetReport buildCommitmentBudgetReport(String title, List<CommitmentBudget> items, Clock clock) {
        Map<String, List<CommitmentBudget>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<CommitmentBudget>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<CommitmentBudget> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.measuredValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new CommitmentBudgetReport(title, totals, counts, clock.now());
    }
}
