package com.acme.finance.investor.fund.assignment;

import com.acme.finance.investor.allocation.item.AllocationRulePolicies;
import com.acme.finance.investor.allocation.item.ManualAllocationLedger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FundSlotFromLedgerBridge {
    private FundSlotFromLedgerBridge() {}

    public static Map<String, Double> summarizeManualAllocationLedgersForSlot(List<ManualAllocationLedger> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ManualAllocationLedger item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<FundSlot> deriveFundSlotsFromLedger(List<ManualAllocationLedger> items) {
        List<FundSlot> out = new ArrayList<>();
        for (ManualAllocationLedger item : items) {
            FundSlot derived = FundSlots.newFundSlot(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileFundSlot(FundSlot item) {
        return AllocationRulePolicies.classifyAllocationRule(item.projectedExposure());
    }
}
