package com.acme.finance.leasing.remeasurement.proposal;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class RemeasurementProposalReports {
    private RemeasurementProposalReports() {}

    public static RemeasurementProposalReport buildRemeasurementProposalReport(String title, List<RemeasurementProposal> items, Clock clock) {
        Map<String, List<RemeasurementProposal>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<RemeasurementProposal>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<RemeasurementProposal> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.netValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new RemeasurementProposalReport(title, totals, counts, clock.now());
    }
}
