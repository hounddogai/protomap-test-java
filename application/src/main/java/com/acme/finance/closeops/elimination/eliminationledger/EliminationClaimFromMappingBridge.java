package com.acme.finance.closeops.elimination.eliminationledger;

import com.acme.finance.closeops.accrual.policy.AccrualMapping;
import com.acme.finance.closeops.accrual.policy.AccrualPreferencePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class EliminationClaimFromMappingBridge {
    private EliminationClaimFromMappingBridge() {}

    public static Map<String, Double> summarizeAccrualMappingsForClaim(List<AccrualMapping> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AccrualMapping item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<EliminationClaim> deriveEliminationClaimsFromMapping(List<AccrualMapping> items) {
        List<EliminationClaim> out = new ArrayList<>();
        for (AccrualMapping item : items) {
            EliminationClaim derived = EliminationClaims.newEliminationClaim(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String computeEliminationClaim(EliminationClaim item) {
        return AccrualPreferencePolicies.accrualPreferenceBucket(item.adjustedExposure());
    }
}
