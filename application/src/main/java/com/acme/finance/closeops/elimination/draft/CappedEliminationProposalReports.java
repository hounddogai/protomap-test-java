package com.acme.finance.closeops.elimination.draft;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class CappedEliminationProposalReports {
    private CappedEliminationProposalReports() {}

    public static CappedEliminationProposalReport buildCappedEliminationProposalReport(String title, List<CappedEliminationProposal> items, Clock clock) {
        Map<String, List<CappedEliminationProposal>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<CappedEliminationProposal>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<CappedEliminationProposal> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new CappedEliminationProposalReport(title, totals, counts, clock.now());
    }
}
