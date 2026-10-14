package com.acme.finance.investor.nav.proposal;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class LegacyNavProposalReports {
    private LegacyNavProposalReports() {}

    public static LegacyNavProposalReport buildLegacyNavProposalReport(String title, List<LegacyNavProposal> items, Clock clock) {
        Map<String, List<LegacyNavProposal>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<LegacyNavProposal>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<LegacyNavProposal> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new LegacyNavProposalReport(title, totals, counts, clock.now());
    }
}
