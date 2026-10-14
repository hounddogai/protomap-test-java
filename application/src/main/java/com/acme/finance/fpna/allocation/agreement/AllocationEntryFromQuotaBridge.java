package com.acme.finance.fpna.allocation.agreement;

import com.acme.finance.fpna.driver.quota.DriverAdjustmentPolicies;
import com.acme.finance.fpna.driver.quota.DriverQuota;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AllocationEntryFromQuotaBridge {
    private AllocationEntryFromQuotaBridge() {}

    public static Map<String, Double> summarizeDriverQuotasForEntry(List<DriverQuota> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DriverQuota item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<AllocationEntry> deriveAllocationEntriesFromQuota(List<DriverQuota> items) {
        List<AllocationEntry> out = new ArrayList<>();
        for (DriverQuota item : items) {
            AllocationEntry derived = AllocationEntries.newAllocationEntry(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String deriveAllocationEntry(AllocationEntry item) {
        return DriverAdjustmentPolicies.driverAdjustmentBucket(item.adjustedLoad());
    }
}
