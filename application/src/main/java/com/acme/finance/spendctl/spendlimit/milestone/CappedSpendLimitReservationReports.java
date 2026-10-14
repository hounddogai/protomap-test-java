package com.acme.finance.spendctl.spendlimit.milestone;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.collections.Lists;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class CappedSpendLimitReservationReports {
    private CappedSpendLimitReservationReports() {}

    public static CappedSpendLimitReservationReport buildCappedSpendLimitReservationReport(String title, List<CappedSpendLimitReservation> items, Clock clock) {
        Map<String, List<CappedSpendLimitReservation>> groups = Lists.groupBy(items, entryValue -> entryValue.groupKey());
        Map<String, Double> totals = new HashMap<>();
        Map<String, Integer> counts = new HashMap<>();
        for (Map.Entry<String, List<CappedSpendLimitReservation>> entryValue : new TreeMap<>(groups).entrySet()) {
            String key = entryValue.getKey();
            List<CappedSpendLimitReservation> members = entryValue.getValue();
            totals.put(key, Math.round(Lists.sumBy(members, entryValue2 -> entryValue2.weightedExposure()) * 100.0) / 100.0);
            counts.put(key, members.size());
        }
        return new CappedSpendLimitReservationReport(title, totals, counts, clock.now());
    }
}
