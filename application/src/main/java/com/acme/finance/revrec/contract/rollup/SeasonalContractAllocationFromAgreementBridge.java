package com.acme.finance.revrec.contract.rollup;

import com.acme.finance.revrec.performanceobligation.cycle.PendingPerformanceObligationAgreement;
import com.acme.finance.revrec.performanceobligation.cycle.PerformanceObligationCyclePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SeasonalContractAllocationFromAgreementBridge {
    private SeasonalContractAllocationFromAgreementBridge() {}

    public static Map<String, Double> summarizePendingPerformanceObligationAgreementsForAllocation(List<PendingPerformanceObligationAgreement> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingPerformanceObligationAgreement item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<SeasonalContractAllocation> deriveSeasonalContractAllocationsFromAgreement(List<PendingPerformanceObligationAgreement> items) {
        List<SeasonalContractAllocation> out = new ArrayList<>();
        for (PendingPerformanceObligationAgreement item : items) {
            SeasonalContractAllocation derived = SeasonalContractAllocations.newSeasonalContractAllocation(
                    item.getCode() + "-draft",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double deriveSeasonalContractAllocation(SeasonalContractAllocation item) {
        return PerformanceObligationCyclePolicies.performanceObligationCycleWeight(6, true);
    }
}
