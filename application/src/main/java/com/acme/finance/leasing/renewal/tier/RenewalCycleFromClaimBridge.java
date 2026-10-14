package com.acme.finance.leasing.renewal.tier;

import com.acme.finance.leasing.amortization.variance.AmortizationVariancePolicies;
import com.acme.finance.leasing.amortization.variance.LenientAmortizationClaim;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RenewalCycleFromClaimBridge {
    private RenewalCycleFromClaimBridge() {}

    public static Map<String, Double> summarizeLenientAmortizationClaimsForCycle(List<LenientAmortizationClaim> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LenientAmortizationClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<RenewalCycle> deriveRenewalCyclesFromClaim(List<LenientAmortizationClaim> items) {
        List<RenewalCycle> out = new ArrayList<>();
        for (LenientAmortizationClaim item : items) {
            RenewalCycle derived = RenewalCycles.newRenewalCycle(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double estimateRenewalCycle(RenewalCycle item) {
        return AmortizationVariancePolicies.amortizationVarianceWeight(2, true);
    }
}
