package com.acme.finance.investor.fund.ledger;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class FundLedgerReports {
    private FundLedgerReports() {}

    public static FundLedgerReport buildFundLedgerReport(String title, List<FundLedger> items, Clock clock) {
        Map<String, List<FundLedger>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<FundLedger>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<FundLedger> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.measuredValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new FundLedgerReport(title, totals, counts, clock.now());
    }
}
