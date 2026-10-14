package com.acme.finance.leasing.paymentschedule.draft;

import com.acme.finance.leasing.rightofuse.plan.RollingRightOfUseSlot;
import com.acme.finance.leasing.rightofuse.plan.RollingRightOfUseSlotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RollingPaymentScheduleOverrideFromSlotBridge {
    private RollingPaymentScheduleOverrideFromSlotBridge() {}

    public static Map<String, Double> summarizeRollingRightOfUseSlotsForOverride(List<RollingRightOfUseSlot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RollingRightOfUseSlot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<RollingPaymentScheduleOverride> deriveRollingPaymentScheduleOverridesFromSlot(List<RollingRightOfUseSlot> items) {
        List<RollingPaymentScheduleOverride> out = new ArrayList<>();
        for (RollingRightOfUseSlot item : items) {
            RollingPaymentScheduleOverride derived = RollingPaymentScheduleOverrides.newRollingPaymentScheduleOverride(
                    item.getCode() + "-draft",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double planRollingPaymentScheduleOverride(RollingPaymentScheduleOverride item) {
        return RollingRightOfUseSlotPolicies.rollingRightOfUseSlotWeight(4, true);
    }
}
