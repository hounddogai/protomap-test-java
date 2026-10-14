package com.acme.finance.investor.fund.mapping;

import com.acme.finance.investor.fund.claim.FundBatchPolicies;
import com.acme.finance.investor.fund.claim.FundClaim;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LegacyFundBaselineFromClaimBridge {
    private LegacyFundBaselineFromClaimBridge() {}

    public static Map<String, Double> summarizeFundClaimsForBaseline(List<FundClaim> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FundClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<LegacyFundBaseline> deriveLegacyFundBaselinesFromClaim(List<FundClaim> items) {
        List<LegacyFundBaseline> out = new ArrayList<>();
        for (FundClaim item : items) {
            LegacyFundBaseline derived = LegacyFundBaselines.newLegacyFundBaseline(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String balanceLegacyFundBaseline(LegacyFundBaseline item) {
        return FundBatchPolicies.normalizeFundBatchCode(item.getCode());
    }
}
