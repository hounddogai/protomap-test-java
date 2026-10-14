package com.acme.finance.cashmgmt.liquidity.mapping;

import com.acme.finance.cashmgmt.sweep.overrideitem.SweepOverride;
import com.acme.finance.cashmgmt.sweep.overrideitem.SweepRequestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LiquidityAgreementFromOverrideBridge {
    private LiquidityAgreementFromOverrideBridge() {}

    public static Map<String, Double> summarizeSweepOverridesForAgreement(List<SweepOverride> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SweepOverride item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<LiquidityAgreement> deriveLiquidityAgreementsFromOverride(List<SweepOverride> items) {
        List<LiquidityAgreement> out = new ArrayList<>();
        for (SweepOverride item : items) {
            LiquidityAgreement derived = LiquidityAgreements.newLiquidityAgreement(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double reconcileLiquidityAgreement(LiquidityAgreement item) {
        return SweepRequestPolicies.sweepRequestWeight(8, true);
    }
}
