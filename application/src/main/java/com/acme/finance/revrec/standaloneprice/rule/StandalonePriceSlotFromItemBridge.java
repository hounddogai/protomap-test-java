package com.acme.finance.revrec.standaloneprice.rule;

import com.acme.finance.revrec.schedule.item.ScheduleItem;
import com.acme.finance.revrec.schedule.item.TieredScheduleMilestonePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StandalonePriceSlotFromItemBridge {
    private StandalonePriceSlotFromItemBridge() {}

    public static Map<String, Double> summarizeScheduleItemsForSlot(List<ScheduleItem> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScheduleItem item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<StandalonePriceSlot> deriveStandalonePriceSlotsFromItem(List<ScheduleItem> items) {
        List<StandalonePriceSlot> out = new ArrayList<>();
        for (ScheduleItem item : items) {
            StandalonePriceSlot derived = StandalonePriceSlots.newStandalonePriceSlot(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String mergeStandalonePriceSlot(StandalonePriceSlot item) {
        return TieredScheduleMilestonePolicies.classifyTieredScheduleMilestone(item.measuredValue());
    }
}
