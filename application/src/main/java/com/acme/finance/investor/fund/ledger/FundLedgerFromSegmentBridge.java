package com.acme.finance.investor.fund.ledger;

import com.acme.finance.investor.allocation.pendingallocationadjustment.AllocationSegment;
import com.acme.finance.investor.allocation.pendingallocationadjustment.FallbackAllocationItemPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FundLedgerFromSegmentBridge {
    private FundLedgerFromSegmentBridge() {}

    public static Map<String, Double> summarizeAllocationSegmentsForLedger(List<AllocationSegment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AllocationSegment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netValue(), Double::sum);
        }
        return totals;
    }

    public static List<FundLedger> deriveFundLedgersFromSegment(List<AllocationSegment> items) {
        List<FundLedger> out = new ArrayList<>();
        for (AllocationSegment item : items) {
            FundLedger derived = FundLedgers.newFundLedger(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double projectFundLedger(FundLedger item) {
        return FallbackAllocationItemPolicies.fallbackAllocationItemWeight(1, true);
    }
}
