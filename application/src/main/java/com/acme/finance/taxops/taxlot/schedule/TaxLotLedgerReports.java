package com.acme.finance.taxops.taxlot.schedule;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class TaxLotLedgerReports {
    private TaxLotLedgerReports() {}

    public static TaxLotLedgerReport buildTaxLotLedgerReport(String title, List<TaxLotLedger> items, Clock clock) {
        Map<String, List<TaxLotLedger>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<TaxLotLedger>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<TaxLotLedger> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.effectiveExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new TaxLotLedgerReport(title, totals, counts, clock.now());
    }
}
