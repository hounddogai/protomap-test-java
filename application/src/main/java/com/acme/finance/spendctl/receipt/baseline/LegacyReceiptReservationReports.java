package com.acme.finance.spendctl.receipt.baseline;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class LegacyReceiptReservationReports {
    private LegacyReceiptReservationReports() {}

    public static LegacyReceiptReservationReport buildLegacyReceiptReservationReport(String title, List<LegacyReceiptReservation> items, Clock clock) {
        Map<String, List<LegacyReceiptReservation>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<LegacyReceiptReservation>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<LegacyReceiptReservation> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedVolume()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new LegacyReceiptReservationReport(title, totals, counts, clock.now());
    }
}
