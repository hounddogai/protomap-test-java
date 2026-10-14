package com.acme.finance.spendctl.vendorspend.schedule;

import com.acme.finance.spendctl.vendorspend.ledger.VendorSpendAllocationPolicies;
import com.acme.finance.spendctl.vendorspend.ledger.VendorSpendLedger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class VendorSpendScheduleFromLedgerBridge {
    private VendorSpendScheduleFromLedgerBridge() {}

    public static Map<String, Double> summarizeVendorSpendLedgersForSchedule(List<VendorSpendLedger> items) {
        Map<String, Double> totals = new HashMap<>();
        for (VendorSpendLedger item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<VendorSpendSchedule> deriveVendorSpendSchedulesFromLedger(List<VendorSpendLedger> items) {
        List<VendorSpendSchedule> out = new ArrayList<>();
        for (VendorSpendLedger item : items) {
            VendorSpendSchedule derived = VendorSpendSchedules.newVendorSpendSchedule(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String rankVendorSpendSchedule(VendorSpendSchedule item) {
        return VendorSpendAllocationPolicies.vendorSpendAllocationBucket(item.projectedValue());
    }
}
