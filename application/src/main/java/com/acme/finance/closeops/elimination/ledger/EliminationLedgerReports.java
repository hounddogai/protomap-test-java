package com.acme.finance.closeops.elimination.ledger;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class EliminationLedgerReports {
    private EliminationLedgerReports() {}

    public static EliminationLedgerReport buildEliminationLedgerReport(String title, List<EliminationLedger> items, Clock clock) {
        Map<String, List<EliminationLedger>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<EliminationLedger>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<EliminationLedger> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.adjustedExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new EliminationLedgerReport(title, totals, counts, clock.now());
    }
}
