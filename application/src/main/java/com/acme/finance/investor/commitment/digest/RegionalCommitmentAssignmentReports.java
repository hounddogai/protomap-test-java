package com.acme.finance.investor.commitment.digest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class RegionalCommitmentAssignmentReports {
    private RegionalCommitmentAssignmentReports() {}

    public static RegionalCommitmentAssignmentReport buildRegionalCommitmentAssignmentReport(String title, List<RegionalCommitmentAssignment> items, Clock clock) {
        Map<String, List<RegionalCommitmentAssignment>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<RegionalCommitmentAssignment>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<RegionalCommitmentAssignment> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedLoad()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new RegionalCommitmentAssignmentReport(title, totals, counts, clock.now());
    }
}
