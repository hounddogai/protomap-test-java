package com.acme.finance.revrec.billing.allocation;

import com.acme.finance.revrec.schedule.slot.StrictScheduleSlot;
import com.acme.finance.revrec.schedule.slot.StrictScheduleSlotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BillingAllocationFromSlotBridge {
    private BillingAllocationFromSlotBridge() {}

    public static Map<String, Double> summarizeStrictScheduleSlotsForAllocation(List<StrictScheduleSlot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StrictScheduleSlot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<BillingAllocation> deriveBillingAllocationsFromSlot(List<StrictScheduleSlot> items) {
        List<BillingAllocation> out = new ArrayList<>();
        for (StrictScheduleSlot item : items) {
            BillingAllocation derived = BillingAllocations.newBillingAllocation(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double settleBillingAllocation(BillingAllocation item) {
        return StrictScheduleSlotPolicies.strictScheduleSlotWeight(2, true);
    }
}
