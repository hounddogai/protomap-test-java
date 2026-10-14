package com.acme.finance.cashmgmt.pool.claim;

import com.acme.finance.cashmgmt.cashposition.preference.BatchedCashPositionAllocationPolicies;
import com.acme.finance.cashmgmt.cashposition.preference.CashPositionPreference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PoolClaimFromPreferenceBridge {
    private PoolClaimFromPreferenceBridge() {}

    public static Map<String, Double> summarizeCashPositionPreferencesForClaim(List<CashPositionPreference> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CashPositionPreference item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<PoolClaim> derivePoolClaimsFromPreference(List<CashPositionPreference> items) {
        List<PoolClaim> out = new ArrayList<>();
        for (CashPositionPreference item : items) {
            PoolClaim derived = PoolClaims.newPoolClaim(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String balancePoolClaim(PoolClaim item) {
        return BatchedCashPositionAllocationPolicies.batchedCashPositionAllocationBucket(item.effectiveVolume());
    }
}
