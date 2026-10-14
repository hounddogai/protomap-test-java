package com.acme.finance.cashmgmt.sweep.proposal;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class StrictSweepProposalReports {
    private StrictSweepProposalReports() {}

    public static StrictSweepProposalReport buildStrictSweepProposalReport(String title, List<StrictSweepProposal> items, Clock clock) {
        Map<String, List<StrictSweepProposal>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<StrictSweepProposal>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<StrictSweepProposal> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.measuredValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new StrictSweepProposalReport(title, totals, counts, clock.now());
    }
}
