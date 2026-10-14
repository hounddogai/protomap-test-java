package com.acme.finance.investor.allocation.cycle;

import com.acme.finance.investor.allocation.pendingallocationadjustment.AllocationRecord;
import com.acme.finance.investor.allocation.pendingallocationadjustment.AllocationRecordPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduledAllocationCycleFromRecordBridge {
    private ScheduledAllocationCycleFromRecordBridge() {}

    public static Map<String, Double> summarizeAllocationRecordsForCycle(List<AllocationRecord> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AllocationRecord item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduledAllocationCycle> deriveScheduledAllocationCyclesFromRecord(List<AllocationRecord> items) {
        List<ScheduledAllocationCycle> out = new ArrayList<>();
        for (AllocationRecord item : items) {
            ScheduledAllocationCycle derived = ScheduledAllocationCycles.newScheduledAllocationCycle(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double settleScheduledAllocationCycle(ScheduledAllocationCycle item) {
        return AllocationRecordPolicies.allocationRecordWeight(1, true);
    }
}
