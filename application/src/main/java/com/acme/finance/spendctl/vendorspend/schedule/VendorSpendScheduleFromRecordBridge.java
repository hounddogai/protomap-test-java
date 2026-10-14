package com.acme.finance.spendctl.vendorspend.schedule;

import com.acme.finance.spendctl.purchasecard.quota.PurchaseCardRecord;
import com.acme.finance.spendctl.purchasecard.quota.PurchaseCardRecordPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class VendorSpendScheduleFromRecordBridge {
    private VendorSpendScheduleFromRecordBridge() {}

    public static Map<String, Double> summarizePurchaseCardRecordsForSchedule(List<PurchaseCardRecord> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PurchaseCardRecord item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<VendorSpendSchedule> deriveVendorSpendSchedulesFromRecord(List<PurchaseCardRecord> items) {
        List<VendorSpendSchedule> out = new ArrayList<>();
        for (PurchaseCardRecord item : items) {
            VendorSpendSchedule derived = VendorSpendSchedules.newVendorSpendSchedule(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double estimateVendorSpendSchedule(VendorSpendSchedule item) {
        return PurchaseCardRecordPolicies.purchaseCardRecordWeight(1, true);
    }
}
