package com.acme.finance.cashmgmt.liquidity.overrideitem;

import com.acme.finance.cashmgmt.liquidity.liquiditymapping.LiquidityTemplate;
import com.acme.finance.cashmgmt.liquidity.liquiditymapping.LiquidityTemplatePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CappedLiquidityRollupFromTemplateBridge {
    private CappedLiquidityRollupFromTemplateBridge() {}

    public static Map<String, Double> summarizeLiquidityTemplatesForRollup(List<LiquidityTemplate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LiquidityTemplate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netValue(), Double::sum);
        }
        return totals;
    }

    public static List<CappedLiquidityRollup> deriveCappedLiquidityRollupsFromTemplate(List<LiquidityTemplate> items) {
        List<CappedLiquidityRollup> out = new ArrayList<>();
        for (LiquidityTemplate item : items) {
            CappedLiquidityRollup derived = CappedLiquidityRollups.newCappedLiquidityRollup(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String mergeCappedLiquidityRollup(CappedLiquidityRollup item) {
        return LiquidityTemplatePolicies.classifyLiquidityTemplate(item.effectiveValue());
    }
}
