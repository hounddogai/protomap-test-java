package com.acme.finance.cashmgmt.cashposition.template;

import com.acme.finance.cashmgmt.sweep.notice.SweepSlot;
import com.acme.finance.cashmgmt.sweep.notice.SweepSlotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CashPositionEntryFromSlotBridge {
    private CashPositionEntryFromSlotBridge() {}

    public static Map<String, Double> summarizeSweepSlotsForEntry(List<SweepSlot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SweepSlot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<CashPositionEntry> deriveCashPositionEntriesFromSlot(List<SweepSlot> items) {
        List<CashPositionEntry> out = new ArrayList<>();
        for (SweepSlot item : items) {
            CashPositionEntry derived = CashPositionEntries.newCashPositionEntry(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String normalizeCashPositionEntry(CashPositionEntry item) {
        return SweepSlotPolicies.sweepSlotBucket(item.measuredValue());
    }
}
