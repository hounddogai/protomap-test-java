package com.acme.finance.credit.creditline.recorditem;

import com.acme.finance.credit.creditline.quota.ManualCreditLineScorePolicies;
import com.acme.finance.credit.creditline.quota.PendingCreditLineSlot;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CreditLineRecordFromSlotBridge {
    private CreditLineRecordFromSlotBridge() {}

    public static Map<String, Double> summarizePendingCreditLineSlotsForRecord(List<PendingCreditLineSlot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingCreditLineSlot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<CreditLineRecord> deriveCreditLineRecordsFromSlot(List<PendingCreditLineSlot> items) {
        List<CreditLineRecord> out = new ArrayList<>();
        for (PendingCreditLineSlot item : items) {
            CreditLineRecord derived = CreditLineRecords.newCreditLineRecord(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String resolveCreditLineRecord(CreditLineRecord item) {
        return ManualCreditLineScorePolicies.manualCreditLineScoreBucket(item.effectiveVolume());
    }
}
