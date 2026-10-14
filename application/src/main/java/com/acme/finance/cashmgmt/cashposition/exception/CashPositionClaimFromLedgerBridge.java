package com.acme.finance.cashmgmt.cashposition.exception;

import com.acme.finance.cashmgmt.pool.ledger.FallbackPoolLedger;
import com.acme.finance.cashmgmt.pool.ledger.LegacyPoolSegmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CashPositionClaimFromLedgerBridge {
    private CashPositionClaimFromLedgerBridge() {}

    public static Map<String, Double> summarizeFallbackPoolLedgersForClaim(List<FallbackPoolLedger> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackPoolLedger item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<CashPositionClaim> deriveCashPositionClaimsFromLedger(List<FallbackPoolLedger> items) {
        List<CashPositionClaim> out = new ArrayList<>();
        for (FallbackPoolLedger item : items) {
            CashPositionClaim derived = CashPositionClaims.newCashPositionClaim(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String projectCashPositionClaim(CashPositionClaim item) {
        return LegacyPoolSegmentPolicies.legacyPoolSegmentBucket(item.weightedLoad());
    }
}
