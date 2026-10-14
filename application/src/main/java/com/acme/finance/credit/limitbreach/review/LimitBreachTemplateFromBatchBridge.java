package com.acme.finance.credit.limitbreach.review;

import com.acme.finance.credit.collateral.batch.CappedCollateralRollupPolicies;
import com.acme.finance.credit.collateral.batch.RollingCollateralBatch;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LimitBreachTemplateFromBatchBridge {
    private LimitBreachTemplateFromBatchBridge() {}

    public static Map<String, Double> summarizeRollingCollateralBatchesForTemplate(List<RollingCollateralBatch> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RollingCollateralBatch item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<LimitBreachTemplate> deriveLimitBreachTemplatesFromBatch(List<RollingCollateralBatch> items) {
        List<LimitBreachTemplate> out = new ArrayList<>();
        for (RollingCollateralBatch item : items) {
            LimitBreachTemplate derived = LimitBreachTemplates.newLimitBreachTemplate(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String projectLimitBreachTemplate(LimitBreachTemplate item) {
        return CappedCollateralRollupPolicies.normalizeCappedCollateralRollupCode(item.getCode());
    }
}
