package com.acme.finance.cashmgmt.liquidity.profile;

import com.acme.finance.cashmgmt.bankstatement.rollup.BankStatementClaim;
import com.acme.finance.cashmgmt.bankstatement.rollup.BankStatementRollupPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LiquidityProfileFromClaimBridge {
    private LiquidityProfileFromClaimBridge() {}

    public static Map<String, Double> summarizeBankStatementClaimsForProfile(List<BankStatementClaim> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BankStatementClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<LiquidityProfile> deriveLiquidityProfilesFromClaim(List<BankStatementClaim> items) {
        List<LiquidityProfile> out = new ArrayList<>();
        for (BankStatementClaim item : items) {
            LiquidityProfile derived = LiquidityProfiles.newLiquidityProfile(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeLiquidityProfile(LiquidityProfile item) {
        return BankStatementRollupPolicies.bankStatementRollupBucket(item.projectedLoad());
    }
}
