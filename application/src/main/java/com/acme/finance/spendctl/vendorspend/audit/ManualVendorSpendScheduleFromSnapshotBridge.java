package com.acme.finance.spendctl.vendorspend.audit;

import com.acme.finance.spendctl.purchasecard.snapshot.FallbackPurchaseCardSnapshot;
import com.acme.finance.spendctl.purchasecard.snapshot.StrictPurchaseCardSchedulePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualVendorSpendScheduleFromSnapshotBridge {
    private ManualVendorSpendScheduleFromSnapshotBridge() {}

    public static Map<String, Double> summarizeFallbackPurchaseCardSnapshotsForSchedule(List<FallbackPurchaseCardSnapshot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackPurchaseCardSnapshot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ManualVendorSpendSchedule> deriveManualVendorSpendSchedulesFromSnapshot(List<FallbackPurchaseCardSnapshot> items) {
        List<ManualVendorSpendSchedule> out = new ArrayList<>();
        for (FallbackPurchaseCardSnapshot item : items) {
            ManualVendorSpendSchedule derived = ManualVendorSpendSchedules.newManualVendorSpendSchedule(
                    item.getCode() + "-plan",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String applyManualVendorSpendSchedule(ManualVendorSpendSchedule item) {
        return StrictPurchaseCardSchedulePolicies.classifyStrictPurchaseCardSchedule(item.effectiveLoad());
    }
}
