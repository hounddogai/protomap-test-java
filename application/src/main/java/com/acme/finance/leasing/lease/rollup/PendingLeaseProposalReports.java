package com.acme.finance.leasing.lease.rollup;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class PendingLeaseProposalReports {
    private PendingLeaseProposalReports() {}

    public static PendingLeaseProposalReport buildPendingLeaseProposalReport(String title, List<PendingLeaseProposal> items, Clock clock) {
        Map<String, List<PendingLeaseProposal>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<PendingLeaseProposal>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<PendingLeaseProposal> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new PendingLeaseProposalReport(title, totals, counts, clock.now());
    }
}
