package com.acme.finance.cashmgmt.bankstatement.entry;

import com.acme.finance.cashmgmt.pool.budget.PoolOverride;
import com.acme.finance.cashmgmt.pool.budget.TieredPoolAgreementPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingBankStatementClaimFromOverrideBridge {
    private PendingBankStatementClaimFromOverrideBridge() {}

    public static Map<String, Double> summarizePoolOverridesForClaim(List<PoolOverride> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PoolOverride item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<PendingBankStatementClaim> derivePendingBankStatementClaimsFromOverride(List<PoolOverride> items) {
        List<PendingBankStatementClaim> out = new ArrayList<>();
        for (PoolOverride item : items) {
            PendingBankStatementClaim derived = PendingBankStatementClaims.newPendingBankStatementClaim(
                    item.getCode() + "-copy",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String rankPendingBankStatementClaim(PendingBankStatementClaim item) {
        return TieredPoolAgreementPolicies.classifyTieredPoolAgreement(item.adjustedExposure());
    }
}
