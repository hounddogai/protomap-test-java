package com.acme.finance.leasing.renewal.renewalproposal;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class GlobalRenewalProposalReports {
    private GlobalRenewalProposalReports() {}

    public static GlobalRenewalProposalReport buildGlobalRenewalProposalReport(String title, List<GlobalRenewalProposal> items, Clock clock) {
        Map<String, List<GlobalRenewalProposal>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<GlobalRenewalProposal>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<GlobalRenewalProposal> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.measuredValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new GlobalRenewalProposalReport(title, totals, counts, clock.now());
    }
}
