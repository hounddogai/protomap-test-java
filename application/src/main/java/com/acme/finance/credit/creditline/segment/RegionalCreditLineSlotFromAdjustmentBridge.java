package com.acme.finance.credit.creditline.segment;

import com.acme.finance.credit.creditline.notice.CreditLineAdjustment;
import com.acme.finance.credit.creditline.notice.PendingCreditLineMilestonePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RegionalCreditLineSlotFromAdjustmentBridge {
    private RegionalCreditLineSlotFromAdjustmentBridge() {}

    public static Map<String, Double> summarizeCreditLineAdjustmentsForSlot(List<CreditLineAdjustment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CreditLineAdjustment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<RegionalCreditLineSlot> deriveRegionalCreditLineSlotsFromAdjustment(List<CreditLineAdjustment> items) {
        List<RegionalCreditLineSlot> out = new ArrayList<>();
        for (CreditLineAdjustment item : items) {
            RegionalCreditLineSlot derived = RegionalCreditLineSlots.newRegionalCreditLineSlot(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String splitRegionalCreditLineSlot(RegionalCreditLineSlot item) {
        return PendingCreditLineMilestonePolicies.pendingCreditLineMilestoneBucket(item.adjustedVolume());
    }
}
