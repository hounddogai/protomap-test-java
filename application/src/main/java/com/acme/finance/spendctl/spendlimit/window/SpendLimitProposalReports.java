package com.acme.finance.spendctl.spendlimit.window;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class SpendLimitProposalReports {
    private SpendLimitProposalReports() {}

    public static SpendLimitProposalReport buildSpendLimitProposalReport(String title, List<SpendLimitProposal> items, Clock clock) {
        Map<String, List<SpendLimitProposal>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<SpendLimitProposal>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<SpendLimitProposal> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new SpendLimitProposalReport(title, totals, counts, clock.now());
    }
}
