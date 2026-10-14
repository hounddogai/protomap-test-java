package com.acme.finance.closeops.elimination.eliminationledger;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class SeasonalEliminationLedgerReports {
    private SeasonalEliminationLedgerReports() {}

    public static SeasonalEliminationLedgerReport buildSeasonalEliminationLedgerReport(String title, List<SeasonalEliminationLedger> items, Clock clock) {
        Map<String, List<SeasonalEliminationLedger>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<SeasonalEliminationLedger>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<SeasonalEliminationLedger> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedTotal()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new SeasonalEliminationLedgerReport(title, totals, counts, clock.now());
    }
}
