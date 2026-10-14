package com.acme.finance.cashmgmt.pool.entry;

import com.acme.finance.cashmgmt.cashposition.reservation.LegacyCashPositionQuota;
import com.acme.finance.cashmgmt.cashposition.reservation.LegacyCashPositionQuotaPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackPoolEntryFromQuotaBridge {
    private FallbackPoolEntryFromQuotaBridge() {}

    public static Map<String, Double> summarizeLegacyCashPositionQuotasForEntry(List<LegacyCashPositionQuota> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyCashPositionQuota item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackPoolEntry> deriveFallbackPoolEntriesFromQuota(List<LegacyCashPositionQuota> items) {
        List<FallbackPoolEntry> out = new ArrayList<>();
        for (LegacyCashPositionQuota item : items) {
            FallbackPoolEntry derived = FallbackPoolEntries.newFallbackPoolEntry(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String normalizeFallbackPoolEntry(FallbackPoolEntry item) {
        return LegacyCashPositionQuotaPolicies.classifyLegacyCashPositionQuota(item.weightedLoad());
    }
}
