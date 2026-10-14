package com.acme.finance.revrec.schedule.batch;

import com.acme.finance.revrec.standaloneprice.rule.StandalonePriceSlot;
import com.acme.finance.revrec.standaloneprice.rule.StandalonePriceSlotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduleOverrideFromSlotBridge {
    private ScheduleOverrideFromSlotBridge() {}

    public static Map<String, Double> summarizeStandalonePriceSlotsForOverride(List<StandalonePriceSlot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StandalonePriceSlot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduleOverride> deriveScheduleOverridesFromSlot(List<StandalonePriceSlot> items) {
        List<ScheduleOverride> out = new ArrayList<>();
        for (StandalonePriceSlot item : items) {
            ScheduleOverride derived = ScheduleOverrides.newScheduleOverride(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double settleScheduleOverride(ScheduleOverride item) {
        return StandalonePriceSlotPolicies.standalonePriceSlotWeight(8, true);
    }
}
