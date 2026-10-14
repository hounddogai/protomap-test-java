package com.acme.finance.leasing.rightofuse.allocation;

import com.acme.finance.leasing.amortization.notice.AmortizationNotice;
import com.acme.finance.leasing.amortization.notice.LenientAmortizationLedgerPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WeightedRightOfUseAllocationFromNoticeBridge {
    private WeightedRightOfUseAllocationFromNoticeBridge() {}

    public static Map<String, Double> summarizeAmortizationNoticesForAllocation(List<AmortizationNotice> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AmortizationNotice item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<WeightedRightOfUseAllocation> deriveWeightedRightOfUseAllocationsFromNotice(List<AmortizationNotice> items) {
        List<WeightedRightOfUseAllocation> out = new ArrayList<>();
        for (AmortizationNotice item : items) {
            WeightedRightOfUseAllocation derived = WeightedRightOfUseAllocations.newWeightedRightOfUseAllocation(
                    item.getCode() + "-draft",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double matchWeightedRightOfUseAllocation(WeightedRightOfUseAllocation item) {
        return LenientAmortizationLedgerPolicies.lenientAmortizationLedgerWeight(5, true);
    }
}
