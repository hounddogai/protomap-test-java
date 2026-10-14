package com.acme.finance.revrec.schedule.slot;

import com.acme.finance.revrec.billing.group.BillingGroup;
import com.acme.finance.revrec.billing.group.BillingGroupPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StrictScheduleSlotFromGroupBridge {
    private StrictScheduleSlotFromGroupBridge() {}

    public static Map<String, Double> summarizeBillingGroupsForSlot(List<BillingGroup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BillingGroup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<StrictScheduleSlot> deriveStrictScheduleSlotsFromGroup(List<BillingGroup> items) {
        List<StrictScheduleSlot> out = new ArrayList<>();
        for (BillingGroup item : items) {
            StrictScheduleSlot derived = StrictScheduleSlots.newStrictScheduleSlot(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String estimateStrictScheduleSlot(StrictScheduleSlot item) {
        return BillingGroupPolicies.classifyBillingGroup(item.effectiveLoad());
    }
}
