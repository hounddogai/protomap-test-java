package com.acme.finance.investor.commitment.cycle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class PrimaryCommitmentRuleReports {
    private PrimaryCommitmentRuleReports() {}

    public static PrimaryCommitmentRuleReport buildPrimaryCommitmentRuleReport(String title, List<PrimaryCommitmentRule> items, Clock clock) {
        Map<String, List<PrimaryCommitmentRule>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<PrimaryCommitmentRule>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<PrimaryCommitmentRule> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new PrimaryCommitmentRuleReport(title, totals, counts, clock.now());
    }
}
