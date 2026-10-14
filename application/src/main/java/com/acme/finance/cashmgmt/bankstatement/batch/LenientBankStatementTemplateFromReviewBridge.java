package com.acme.finance.cashmgmt.bankstatement.batch;

import com.acme.finance.cashmgmt.liquidity.tier.LiquidityReview;
import com.acme.finance.cashmgmt.liquidity.tier.LiquidityReviewPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LenientBankStatementTemplateFromReviewBridge {
    private LenientBankStatementTemplateFromReviewBridge() {}

    public static Map<String, Double> summarizeLiquidityReviewsForTemplate(List<LiquidityReview> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LiquidityReview item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netValue(), Double::sum);
        }
        return totals;
    }

    public static List<LenientBankStatementTemplate> deriveLenientBankStatementTemplatesFromReview(List<LiquidityReview> items) {
        List<LenientBankStatementTemplate> out = new ArrayList<>();
        for (LiquidityReview item : items) {
            LenientBankStatementTemplate derived = LenientBankStatementTemplates.newLenientBankStatementTemplate(
                    item.getCode() + "-plan",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static double allocateLenientBankStatementTemplate(LenientBankStatementTemplate item) {
        return LiquidityReviewPolicies.liquidityReviewWeight(5, true);
    }
}
