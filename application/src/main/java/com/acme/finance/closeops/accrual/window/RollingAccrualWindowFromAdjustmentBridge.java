package com.acme.finance.closeops.accrual.window;

import com.acme.finance.closeops.accrual.adjustment.AccrualAuditPolicies;
import com.acme.finance.closeops.accrual.adjustment.LegacyAccrualAdjustment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RollingAccrualWindowFromAdjustmentBridge {
    private RollingAccrualWindowFromAdjustmentBridge() {}

    public static Map<String, Double> summarizeLegacyAccrualAdjustmentsForWindow(List<LegacyAccrualAdjustment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyAccrualAdjustment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<RollingAccrualWindow> deriveRollingAccrualWindowsFromAdjustment(List<LegacyAccrualAdjustment> items) {
        List<RollingAccrualWindow> out = new ArrayList<>();
        for (LegacyAccrualAdjustment item : items) {
            RollingAccrualWindow derived = RollingAccrualWindows.newRollingAccrualWindow(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double rankRollingAccrualWindow(RollingAccrualWindow item) {
        return AccrualAuditPolicies.accrualAuditWeight(8, true);
    }
}
