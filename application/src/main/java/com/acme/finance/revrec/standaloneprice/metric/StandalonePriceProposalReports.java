package com.acme.finance.revrec.standaloneprice.metric;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class StandalonePriceProposalReports {
    private StandalonePriceProposalReports() {}

    public static StandalonePriceProposalReport buildStandalonePriceProposalReport(String title, List<StandalonePriceProposal> items, Clock clock) {
        Map<String, List<StandalonePriceProposal>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<StandalonePriceProposal>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<StandalonePriceProposal> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new StandalonePriceProposalReport(title, totals, counts, clock.now());
    }
}
