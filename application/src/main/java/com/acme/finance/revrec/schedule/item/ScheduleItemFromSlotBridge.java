package com.acme.finance.revrec.schedule.item;

import com.acme.finance.revrec.billing.slot.BillingNoticePolicies;
import com.acme.finance.revrec.billing.slot.BillingSlot;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduleItemFromSlotBridge {
    private ScheduleItemFromSlotBridge() {}

    public static Map<String, Double> summarizeBillingSlotsForItem(List<BillingSlot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BillingSlot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedValue(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduleItem> deriveScheduleItemsFromSlot(List<BillingSlot> items) {
        List<ScheduleItem> out = new ArrayList<>();
        for (BillingSlot item : items) {
            ScheduleItem derived = ScheduleItems.newScheduleItem(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double splitScheduleItem(ScheduleItem item) {
        return BillingNoticePolicies.billingNoticeWeight(6, true);
    }
}
