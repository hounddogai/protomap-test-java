package com.acme.finance.cashmgmt.cashposition.digest;

import com.acme.finance.cashmgmt.sweep.target.GlobalSweepAssignment;
import com.acme.finance.cashmgmt.sweep.target.GlobalSweepAssignmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CashPositionAllocationFromAssignmentBridge {
    private CashPositionAllocationFromAssignmentBridge() {}

    public static Map<String, Double> summarizeGlobalSweepAssignmentsForAllocation(List<GlobalSweepAssignment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (GlobalSweepAssignment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<CashPositionAllocation> deriveCashPositionAllocationsFromAssignment(List<GlobalSweepAssignment> items) {
        List<CashPositionAllocation> out = new ArrayList<>();
        for (GlobalSweepAssignment item : items) {
            CashPositionAllocation derived = CashPositionAllocations.newCashPositionAllocation(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String computeCashPositionAllocation(CashPositionAllocation item) {
        return GlobalSweepAssignmentPolicies.normalizeGlobalSweepAssignmentCode(item.getCode());
    }
}
