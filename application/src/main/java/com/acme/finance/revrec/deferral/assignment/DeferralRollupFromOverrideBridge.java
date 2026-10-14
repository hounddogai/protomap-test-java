package com.acme.finance.revrec.deferral.assignment;

import com.acme.finance.revrec.schedule.batch.ScheduleOverride;
import com.acme.finance.revrec.schedule.batch.ScheduleOverridePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DeferralRollupFromOverrideBridge {
    private DeferralRollupFromOverrideBridge() {}

    public static Map<String, Double> summarizeScheduleOverridesForRollup(List<ScheduleOverride> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScheduleOverride item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<DeferralRollup> deriveDeferralRollupsFromOverride(List<ScheduleOverride> items) {
        List<DeferralRollup> out = new ArrayList<>();
        for (ScheduleOverride item : items) {
            DeferralRollup derived = DeferralRollups.newDeferralRollup(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String planDeferralRollup(DeferralRollup item) {
        return ScheduleOverridePolicies.scheduleOverrideBucket(item.measuredValue());
    }
}
