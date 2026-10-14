package com.acme.finance.taxops.taxlot.rollup;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class DefaultTaxLotDraftReports {
    private DefaultTaxLotDraftReports() {}

    public static DefaultTaxLotDraftReport buildDefaultTaxLotDraftReport(String title, List<DefaultTaxLotDraft> items, Clock clock) {
        Map<String, List<DefaultTaxLotDraft>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<DefaultTaxLotDraft>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<DefaultTaxLotDraft> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.measuredValue()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new DefaultTaxLotDraftReport(title, totals, counts, clock.now());
    }
}
