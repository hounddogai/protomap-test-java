package com.acme.finance.fpna.scenario.proposal;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class RegionalScenarioProposalReports {
    private RegionalScenarioProposalReports() {}

    public static RegionalScenarioProposalReport buildRegionalScenarioProposalReport(String title, List<RegionalScenarioProposal> items, Clock clock) {
        Map<String, List<RegionalScenarioProposal>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<RegionalScenarioProposal>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<RegionalScenarioProposal> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new RegionalScenarioProposalReport(title, totals, counts, clock.now());
    }
}
